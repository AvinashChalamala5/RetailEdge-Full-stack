package com.retailedge.controller;

import com.retailedge.dto.response.KeyMetricsDTO;
import com.retailedge.dto.response.SalesDataDTO;
import com.retailedge.dto.response.TopProductDTO;
import com.retailedge.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
@PreAuthorize("hasRole('ADMIN')")
public class DashboardController {
    
    @Autowired
    private DashboardService dashboardService;
    
    @GetMapping("/metrics")
    public ResponseEntity<KeyMetricsDTO> getKeyMetrics() {
        KeyMetricsDTO metrics = dashboardService.getKeyMetrics();
        return ResponseEntity.ok(metrics);
    }
    
    @GetMapping("/sales")
    public ResponseEntity<List<SalesDataDTO>> getSalesData(
            @RequestParam(required = false, defaultValue = "monthly") String period) {
        List<SalesDataDTO> salesData = dashboardService.getSalesData(period);
        return ResponseEntity.ok(salesData);
    }
    
    @GetMapping("/top-products")
    public ResponseEntity<List<TopProductDTO>> getTopProducts() {
        List<TopProductDTO> topProducts = dashboardService.getTopProducts();
        return ResponseEntity.ok(topProducts);
    }
}
