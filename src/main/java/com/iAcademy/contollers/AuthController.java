package com.iAcademy.contollers;

import com.iAcademy.Service.AuthService;
import com.iAcademy.dtos.Credentials;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

private final AuthService authService;

public AuthController(AuthService authService){
    this.authService =authService;
}
@PostMapping("/login")
    public String Login(@RequestBody Credentials credentials){
    return authService.login(credentials);
}


}
