
package com.company.vehicles.exception.domain;
import org.springframework.http.HttpStatus;

import com.company.vehicles.exception.base.ApplicationException;

public class NotFoundException extends ApplicationException {
    public NotFoundException(String message) {
        super(HttpStatus.NOT_FOUND, message);
    }
}