package com.company.vehicles.entity;

import com.company.vehicles.dto.OperationResponseDto;
import com.company.vehicles.dto.VehicleRequestDto;
import com.company.vehicles.dto.VehicleResponseDto;

public class Vehicle {
private long id;
    private String brand;
    private String model;
    private double price;
    private int stock;

public Vehicle() {
    }
    public Vehicle(int id, String brand, String model, double price, int stock) {
        if (price < 0)
            throw new IllegalArgumentException("El precio no puede ser negativo");
        if (stock < 0)
            throw new IllegalArgumentException("El stock no puede ser negativo");

        this.id = id;
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.stock = stock;
    }

    public VehicleResponseDto toResponseDto() {
        VehicleResponseDto dto = new VehicleResponseDto();
        dto.id = this.id;
        dto.brand = this.brand;
        dto.model = this.model;
        dto.price = this.price;
        dto.stock = this.stock;
        return dto;
    }
    
    public VehicleRequestDto toRequestDto() {
        if (this.id <= 0) {
            throw new IllegalArgumentException("El id es obligatorio y debe ser mayor a cero");
        }
        if (this.stock < 0) {
            throw new IllegalArgumentException("El stock debe ser un valor entero mayor o igual a cero");
        }
        
        VehicleRequestDto dto = new VehicleRequestDto();
        dto.id = this.id;
        dto.stock = this.stock;
        return dto;
    }
    //operacion de negocio(eliminacion logica),retorna un DTO con mensaje descriptivo
    public OperationResponseDto toOperationResponseDto(String message) {
        OperationResponseDto dto = new OperationResponseDto();
        dto.message = message;
        return dto;
    }

    
}