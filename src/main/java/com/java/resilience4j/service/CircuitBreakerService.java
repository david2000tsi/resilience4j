package com.java.resilience4j.service;

import org.springframework.stereotype.Service;

import com.java.resilience4j.util.Utils;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class CircuitBreakerService {

	@CircuitBreaker(name = "cb", fallbackMethod = "fallback")
	public String run(String s) {
		log.debug("Iniciando execução, recebido [" + s + "]");
		if(s.equals("wait")) {
			// Waiting 1500ms...
			// the circuit breaker configuration time is 1000ms.
			Utils.sleep(1500, log);
			// Throwing an exception to trigger the circuit breaker...
			throw new RuntimeException();
		}
		return "Success";
	}

	public String fallback(String s, Throwable t) {
		String fb = "Fallback : [" + s + "]: " + t.getMessage();
		log.warn(fb);
		return fb;
	}
}
