package com.retailedge.service;

import com.retailedge.dto.response.InventoryItemDTO;
import com.retailedge.entity.Product;
import com.retailedge.exception.ResourceNotFoundException;
import com.retailedge.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class InventoryService {
    
    @Autowired
    private ProductRepository productRepository;
    
    public List<InventoryItemDTO> getInventory() {
        return productRepository.findAll().stream()
                .map(product -> new InventoryItemDTO(
                        product.getId(),
                        product.getName(),
                        product.getStock(),
                        product.getLowStockThreshold()
                ))
                .collect(Collectors.toList());
    }
    
    @Transactional
    public InventoryItemDTO updateLowStockThreshold(UUID productId, Integer threshold) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + productId));
        
        product.setLowStockThreshold(threshold);
        Product updatedProduct = productRepository.save(product);
        
        return new InventoryItemDTO(
                updatedProduct.getId(),
                updatedProduct.getName(),
                updatedProduct.getStock(),
                updatedProduct.getLowStockThreshold()
        );
    }
}
