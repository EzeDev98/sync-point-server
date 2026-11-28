package com.sp.syncPoint;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.retry.annotation.EnableRetry;
import org.springframework.scheduling.annotation.EnableScheduling;

/** Spring Boot entry point for the SyncPoint server. */
@SpringBootApplication
@EnableRetry
@EnableScheduling
public class SyncPointApplication {
	public static void main(String[] args) {
		SpringApplication.run(SyncPointApplication.class, args);
	}
}
