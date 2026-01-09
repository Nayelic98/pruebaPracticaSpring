package com.company.vehicles.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.company.vehicles.dto.OperationResponseDto;
import com.company.vehicles.dto.VehicleResponseDto;

@Service
public class VehicleServiceImpl implements VehicleService {

    @Override
    public List<VehicleResponseDto> getAllVehicles() {
        return new ArrayList<>();
    }

    @Override
    public List<VehicleResponseDto> getLowStockExpensive() {
        return new ArrayList<>();
    }

    @Override
    public List<OperationResponseDto> deleteByModel() {
        return new ArrayList<>();
    }

    @Override
    public List<VehicleResponseDto> updateStock() {
        return new ArrayList<>();
    }
}