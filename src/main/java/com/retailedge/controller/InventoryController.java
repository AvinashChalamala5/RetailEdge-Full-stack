package com.retailedge.controller;

import com.retailedge.dto.request.UpdateThresholdRequest;
import com.retailedge.dto.response.InventoryItemDTO;
import com.retailedge.service.InventoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/inventory")
@PreAuthorize("hasRole('ADMIN')")
public class InventoryController {
    
    @Autowired
    private InventoryService inventoryService;
    
    @GetMapping
    public ResponseEntity<List<InventoryItemDTO>> getInventory() {
        List<InventoryItemDTO> inventory = inventoryService.getInventory();
        return ResponseEntity.ok(inventory);
    }
    
    @PutMapping("/{productId}/threshold")
    public ResponseEntity<InventoryItemDTO> updateLowStockThreshold(
            @PathVariable UUID productId,
            @Valid @RequestBody UpdateThresholdRequest request) {
        InventoryItemDTO item = inventoryService.updateLowStockThreshold(productId, request.getThreshold());
        return ResponseEntity.ok(item);
    }
}
