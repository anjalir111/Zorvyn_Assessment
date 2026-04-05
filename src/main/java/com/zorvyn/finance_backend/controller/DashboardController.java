package com.zorvyn.finance_backend.controller;

import com.zorvyn.finance_backend.dto.SummaryDTO;
import com.zorvyn.finance_backend.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService service;

    @GetMapping("/summary")
    public SummaryDTO getSummary() {
        return service.getSummary();
    }

    @GetMapping("/trend")
    public Map<String, Double> trend() {
        return service.monthlyTrend();
    }
}