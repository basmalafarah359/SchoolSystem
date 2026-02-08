package com.iAcademy.Service;

import com.iAcademy.Document.User;
import com.iAcademy.Repositories.UserRepository;
import com.iAcademy.Utils.JwtUtils;
import com.iAcademy.dtos.Credentials;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
private final UserRepository userRepository;
private final PasswordEncoder passwordEncoder;
private final JwtUtils jwtUtils;

public AuthService(UserRepository userRepository,
                   PasswordEncoder paswordEncoder,
                   JwtUtils jwtUtils){
    this.userRepository=userRepository;
    this.jwtUtils=jwtUtils;
    this.passwordEncoder=paswordEncoder;

}
public String login(Credentials credentials){

    User user =userRepository.findByEmail(credentials.email())
            .orElseThrow(()
    ->new RuntimeException("invalid credentials"));
    if (!passwordEncoder.matches(credentials.password(),user.getPassword())){
    throw new RuntimeException("invalid credentials");

    }
    return jwtUtils.generateToken(user);
}

}
