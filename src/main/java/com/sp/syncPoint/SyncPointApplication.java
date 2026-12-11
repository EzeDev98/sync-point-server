package com.sp.syncPoint;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.retry.annotation.EnableRetry;

/** Spring Boot entry point for the SyncPoint server. */
@SpringBootApplication
@EnableRetry
public class SyncPointApplication {
	public static void main(String[] args) {
		SpringApplication.run(SyncPointApplication.class, args);
	}
}
