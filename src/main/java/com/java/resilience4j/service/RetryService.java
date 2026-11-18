package com.java.resilience4j.service;

import org.springframework.stereotype.Service;

import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class RetryService {

	@Retry(name = "rt", fallbackMethod = "fallback")
	public String run(String str) {
		log.debug("Iniciando execução");
		if("ex".equalsIgnoreCase(str)) {
			throw new RuntimeException("Parameter error!!!");
		}
		return "Success";
	}

	public String fallback(String str, Throwable t) {
		String fb = "Fallback : [" + str + "]: " + t.getMessage();
		log.warn(fb);
		return fb;
	}
}
