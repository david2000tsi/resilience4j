package com.java.resilience4j.util;

import org.slf4j.Logger;

public class Utils {

	private Utils() {}
	
	public static void sleep(long t, Logger log) {
		try {
			Thread.sleep(t);
		} catch(InterruptedException e) {
			log.error("sleep interrupt: " + e.getMessage());
			Thread.currentThread().interrupt();
		} catch(Exception e) {
			log.error("sleep error: " + e.getMessage());
		}
	}
}
