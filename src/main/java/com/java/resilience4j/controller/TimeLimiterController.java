package com.java.resilience4j.controller;

import java.util.concurrent.CompletableFuture;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.java.resilience4j.service.TimeLimiterService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(path = "/tl")
@RequiredArgsConstructor
public class TimeLimiterController {

	private final TimeLimiterService timeLimiterService;

	@GetMapping(value = "/{str}")
	public CompletableFuture<String> executarAcao(@PathVariable String str) {
		return this.timeLimiterService.run(str);
	}

}
