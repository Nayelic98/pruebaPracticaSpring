package com.company.vehicles.service.impl;

import java.util.List;

import com.company.vehicles.dto.OperationResponseDto;
import com.company.vehicles.dto.VehicleResponseDto;
import com.company.vehicles.entity.Vehicle;
//get/api/vehicles
//get api/vehicles/stock
//patch /api/vehicles/low-stock-expensive
public interface VehicleService {

    // GET /api/vehicles
    List<VehicleResponseDto> getAllVehicles();

    // GET /api/vehicles/low-stock-expensive
    List<VehicleResponseDto> getLowStockExpensive();

    // PATCH /api/vehicles
    List<OperationResponseDto> deleteByModel();

    // PATCH /api/vehicles/stock
    List<VehicleResponseDto> updateStock();
}

