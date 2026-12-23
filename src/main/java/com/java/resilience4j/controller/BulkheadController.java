package com.java.resilience4j.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.java.resilience4j.service.BulkheadService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(path = "/bh")
@RequiredArgsConstructor
public class BulkheadController {

	private final BulkheadService bulkheadService;

	@GetMapping(value = "/{str}")
	public ResponseEntity<String> executarAcao(@PathVariable String str) {
		return ResponseEntity.ok(this.bulkheadService.run(str));
	}

}
