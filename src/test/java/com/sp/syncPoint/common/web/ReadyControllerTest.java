package com.sp.syncPoint.common.web;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.redisson.api.RBucket;
import org.redisson.api.RedissonClient;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/** Verifies /ready reports each dependency and returns 200 only when all of them are up. */
class ReadyControllerTest {

    private final JdbcTemplate jdbcTemplate = mock(JdbcTemplate.class);
    private final RedissonClient redissonClient = mock(RedissonClient.class);
    private final RBucket<Object> bucket = mock(RBucket.class);
    private final AtomicInteger authStatus = new AtomicInteger(200);
    private HttpServer authServer;
    private ReadyController controller;

    @BeforeEach
    void setUp() throws IOException {
        authServer = HttpServer.create(new InetSocketAddress("localhost", 0), 0);
        authServer.createContext("/actuator/health", exchange -> {
            exchange.sendResponseHeaders(authStatus.get(), -1);
            exchange.close();
        });
        authServer.start();
        when(jdbcTemplate.queryForObject("SELECT 1", Integer.class)).thenReturn(1);
        doReturn(bucket).when(redissonClient).getBucket(anyString());
        String healthUrl = "http://localhost:" + authServer.getAddress().getPort() + "/actuator/health";
        controller = new ReadyController(jdbcTemplate, redissonClient, healthUrl);
    }

    @AfterEach
    void tearDown() {
        authServer.stop(0);
    }

    @SuppressWarnings("unchecked")
    private Map<String, String> services(Map<String, Object> body) {
        return (Map<String, String>) body.get("services");
    }

    @Test
    void ready_returns200_whenEverythingIsUp() {
        var response = controller.ready();

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).containsEntry("status", "UP");
        assertThat(services(response.getBody())).containsOnly(
                Map.entry("database", "UP"), Map.entry("redis", "UP"), Map.entry("auth", "UP"));
    }

    @Test
    void ready_returns503_whenInternalAuthIsStillWaking() {
        authStatus.set(503);

        var response = controller.ready();

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.SERVICE_UNAVAILABLE);
        assertThat(services(response.getBody())).containsEntry("auth", "DOWN").containsEntry("database", "UP");
    }

    @Test
    void ready_returns503_whenDatabaseFails() {
        when(jdbcTemplate.queryForObject("SELECT 1", Integer.class))
                .thenThrow(new DataAccessResourceFailureException("db down"));

        var response = controller.ready();

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.SERVICE_UNAVAILABLE);
        assertThat(services(response.getBody())).containsEntry("database", "DOWN").containsEntry("auth", "UP");
    }

    @Test
    void ready_returns503_whenRedisFails() {
        when(bucket.isExists()).thenThrow(new IllegalStateException("redis down"));

        var response = controller.ready();

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.SERVICE_UNAVAILABLE);
        assertThat(services(response.getBody())).containsEntry("redis", "DOWN");
    }
}
