package com.pillog.backend;

import java.sql.Connection;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {
	
	private final DataSource dataSource;
	
	public HealthController(DataSource dataSource) {
		this.dataSource = dataSource;
	}
	
	@GetMapping("/health")
	public Map<String, Object> health() {
		try (Connection conn = dataSource.getConnection()) {
			return Map.of("ok", true, "db", "connected");
		} catch (Exception e) {
			return Map.of("ok", false, "db", "disconnected", "error", e.getMessage());
		}
	}

}
