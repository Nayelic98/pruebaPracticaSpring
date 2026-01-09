package com.company.vehicles.dto;

import jakarta.validation.constraints.Min;

public class VehicleRequestDto {
    public long id;
    

    @Min(0)
    public int stock;
    //id obligatorio
    //stock ser un valor mayor o igual a cero
    //solo se usa para actualizacion de stock
}
