package com.pillog.backend.nutrient.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pillog.backend.nutrient.model.Report;
import com.pillog.backend.nutrient.service.ReportService;

@RestController
@RequestMapping("/api/analysis/report")
public class ReportController {
	private final ReportService service;
	
	public ReportController(ReportService service) {
		this.service = service;
	}
	
	
	@GetMapping
	public Report getReport(@AuthenticationPrincipal Integer memberId) {
		return service.getReport(memberId);
	}
}
