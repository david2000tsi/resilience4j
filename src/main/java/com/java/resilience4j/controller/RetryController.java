package com.java.resilience4j.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.java.resilience4j.service.RetryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(path = "/rt")
@RequiredArgsConstructor
public class RetryController {

	private final RetryService retryService;

	@GetMapping(value = "/{str}")
	public ResponseEntity<String> executarAcao(@PathVariable String str) {
		return ResponseEntity.ok(this.retryService.run(str));
	}

}
