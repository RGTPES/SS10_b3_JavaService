package org.example.ss10_b3_javaservice.controller;

import jakarta.validation.Valid;
import org.example.ss10_b3_javaservice.model.dto.WarehouseKeeperCreateDTO;
import org.example.ss10_b3_javaservice.service.WarehouseKeeperService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/keepers")
public class WarehouseKeeperController {
    @Autowired
    private WarehouseKeeperService warehouseKeeperService;

    @PostMapping
    public ResponseEntity<?> createKeeper(@Valid @RequestBody WarehouseKeeperCreateDTO warehouseKeeperCreateDTO) {
        return warehouseKeeperService.createKeeper(warehouseKeeperCreateDTO);
    }
}
