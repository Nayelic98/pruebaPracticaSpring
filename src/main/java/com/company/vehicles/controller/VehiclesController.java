package com.company.vehicles.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.company.vehicles.dto.OperationResponseDto;
import com.company.vehicles.dto.VehicleResponseDto;
import com.company.vehicles.service.impl.VehicleService;

@RestController
@RequestMapping("/api/vehicles")
public class VehiclesController {

    private final VehicleService service;

    public VehiclesController(VehicleService service) {
        this.service = service;
    }

    // GET /api/vehicles
    @GetMapping
    public ResponseEntity<List<VehicleResponseDto>> getAllVehicles() {
        return ResponseEntity.ok(service.getAllVehicles());
    }

    // GET /api/vehicles/low-stock-expensive
    @GetMapping("/low-stock-expensive")
    public ResponseEntity<List<VehicleResponseDto>> getLowStockExpensive() {
        return ResponseEntity.ok(service.getLowStockExpensive());
    }

    // PATCH /api/vehicles
    @PatchMapping
    public ResponseEntity<List<OperationResponseDto>> deleteByModel() {
        return ResponseEntity.ok(service.deleteByModel());
    }

    // PATCH /api/vehicles/stock
    @PatchMapping("/stock")
    public ResponseEntity<List<VehicleResponseDto>> updateStock() {
        return ResponseEntity.ok(service.updateStock());
    }
}
