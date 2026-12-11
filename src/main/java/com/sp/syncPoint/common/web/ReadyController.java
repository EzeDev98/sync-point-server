package com.sp.syncPoint.common.web;

import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

/**
 * Readiness check used by the client while the free-tier servers wake up. It answers 200 only when the
 * database, Redis (rate limiting) and Internal Auth all respond, so "ready" means login and registration will work.
 * Otherwise it answers 503 with the state of each service. It only runs when someone calls it and is never scheduled.
 */
@RestController
@RequestMapping("${app.title}")
public class ReadyController {

    private static final long CHECK_TIMEOUT_SECONDS = 4;

    private final JdbcTemplate jdbcTemplate;
    private final RedissonClient redissonClient;
    private final RestClient authClient;
    private final String authHealthUrl;

    public ReadyController(JdbcTemplate jdbcTemplate,
                           RedissonClient redissonClient,
                           @Value("${internal-auth.health-url}") String authHealthUrl) {
        this.jdbcTemplate = jdbcTemplate;
        this.redissonClient = redissonClient;
        this.authHealthUrl = authHealthUrl;
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(2_000);
        factory.setReadTimeout(3_000);
        this.authClient = RestClient.builder().requestFactory(factory).build();
    }

    @GetMapping("/ready")
    public ResponseEntity<Map<String, Object>> ready() {
        // The three checks run side by side so a slow service does not add to the others' time.
        CompletableFuture<String> database = check(() -> jdbcTemplate.queryForObject("SELECT 1", Integer.class));
        CompletableFuture<String> redis = check(() -> redissonClient.getBucket("ready:probe").isExists());
        CompletableFuture<String> auth = check(() -> authClient.get().uri(authHealthUrl).retrieve().toBodilessEntity());

        Map<String, String> services = new LinkedHashMap<>();
        services.put("database", database.join());
        services.put("redis", redis.join());
        services.put("auth", auth.join());

        boolean up = services.values().stream().allMatch("UP"::equals);
        return ResponseEntity
                .status(up ? HttpStatus.OK : HttpStatus.SERVICE_UNAVAILABLE)
                .body(Map.of("status", up ? "UP" : "DOWN", "services", services));
    }

    private CompletableFuture<String> check(Runnable probe) {
        return CompletableFuture.supplyAsync(() -> {
                    probe.run();
                    return "UP";
                })
                .completeOnTimeout("DOWN", CHECK_TIMEOUT_SECONDS, TimeUnit.SECONDS)
                .exceptionally(error -> "DOWN");
    }
}
