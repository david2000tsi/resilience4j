package com.java.resilience4j.service;

import org.springframework.stereotype.Service;

import com.java.resilience4j.util.Utils;

import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class BulkheadService {

	@Bulkhead(name = "bh", fallbackMethod = "fallback")
	public String run(String str) {
		String name = Thread.currentThread().getName();
		log.debug("Iniciando execução: {}", name);
		if(str.equals("wait")) {
			// Waiting 2500...
			Utils.sleep(2500, log);
		}
		log.debug("Retornando sucesso: {}", name);
		return "Success";
	}

	public String fallback(String str, Throwable t) {
		String fb = "Fallback : [" + str + "]: " + t.getMessage() + " Thread: {}" + Thread.currentThread().getName();
		log.warn(fb);
		return fb;
	}
}
