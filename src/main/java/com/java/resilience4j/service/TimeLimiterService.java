package com.java.resilience4j.service;

import java.util.concurrent.CompletableFuture;

import org.springframework.stereotype.Service;

import com.java.resilience4j.util.Utils;

import io.github.resilience4j.timelimiter.annotation.TimeLimiter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class TimeLimiterService {

	@TimeLimiter(name = "tl", fallbackMethod = "fallback")
	public CompletableFuture<String> run(String str) {
		log.debug("Iniciando execução");
		return CompletableFuture.supplyAsync(() -> {
			Utils.sleep("ex".equalsIgnoreCase(str) ? 3000 : 1000, log);
			return "Success";
		});
	}

	public CompletableFuture<String> fallback(String str, Throwable t) {
		String fb = "Fallback : [" + str + "]: " + t.getMessage();
		log.warn(fb);
		return CompletableFuture.completedFuture(fb);
	}
}
