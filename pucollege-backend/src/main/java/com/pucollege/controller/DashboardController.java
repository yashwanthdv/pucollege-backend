package com.pucollege.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.pucollege.dto.DashboardResponse;
import com.pucollege.service.DashboardService;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin("*")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    @GetMapping("/admin")
    public DashboardResponse getAdminDashboard() {

        return dashboardService.getDashboardData();
    }
}