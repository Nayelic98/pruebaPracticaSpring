package com.company.vehicles.dto;

import jakarta.validation.constraints.Min;

public class VehicleResponseDto {
    public long id;
    public String brand;
    public String model;
    
    @Min(0)
    public double price;

    @Min(0)
    public int stock;
}
