package org.example.ss10_b3_javaservice.controller;

import jakarta.validation.Valid;
import org.example.ss10_b3_javaservice.model.dto.InventoryRequestDTO;
import org.example.ss10_b3_javaservice.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {
    @Autowired
    private InventoryService inventoryService;

    @PostMapping("/import")
    public ResponseEntity<?> importProduct(@Valid @RequestBody InventoryRequestDTO inventoryRequestDTO) {
        return inventoryService.importProduct(inventoryRequestDTO);
    }

    @PostMapping("/export")
    public ResponseEntity<?> exportProduct(@Valid @RequestBody InventoryRequestDTO inventoryRequestDTO) {
        return inventoryService.exportProduct(inventoryRequestDTO);
    }

    @GetMapping("/low-stock")
    public ResponseEntity<?> getLowStockProducts() {
        return inventoryService.getLowStockProducts();
    }
}
