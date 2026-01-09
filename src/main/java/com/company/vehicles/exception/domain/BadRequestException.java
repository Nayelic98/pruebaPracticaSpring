package com.company.vehicles.exception.domain;

import org.springframework.http.HttpStatus;

import com.company.vehicles.exception.base.ApplicationException;


public class BadRequestException extends ApplicationException {
    public BadRequestException(String message) {
        super(HttpStatus.BAD_REQUEST, message);
    }
}