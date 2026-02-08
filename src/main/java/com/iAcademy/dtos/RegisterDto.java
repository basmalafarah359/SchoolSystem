package com.iAcademy.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record RegisterDto(
        String name,
                           @NotBlank
                           @Email
                           String email,
                           @NotBlank
                           String password,
                           @NotBlank
                           String confirmPassword,
                           String phone,
                           String address  ){




}
