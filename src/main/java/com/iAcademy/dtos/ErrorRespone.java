package com.iAcademy.dtos;

import org.springframework.http.HttpStatus;

import java.time.Instant;

public record ErrorRespone(
        String message,
        HttpStatus status,
        Instant timestamp


) {


}
