package com.scm.springsecuritydemo.controller;

import com.scm.springsecuritydemo.config.security.JwtUtil;
import com.scm.springsecuritydemo.dto.LoginUserDTO;
import com.scm.springsecuritydemo.dto.RegisterUserDTO;
import com.scm.springsecuritydemo.dto.AuthenticationResponse;
import com.scm.springsecuritydemo.entities.Role;
import com.scm.springsecuritydemo.entities.User;
import com.scm.springsecuritydemo.service.RegisterUserService;
import com.scm.springsecuritydemo.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final RegisterUserService registerUserService;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;

    @PostMapping("/register")
    public ResponseEntity<?> register(
            @Valid @RequestBody RegisterUserDTO registerUserDTO) {

        User user = registerUserService.registerUser(
                registerUserDTO.getEmail(),
                registerUserDTO.getPassword()
        );

        return ResponseEntity.ok(user); // ❌ problem
    }


    @PostMapping("/login")
    public ResponseEntity<AuthenticationResponse> loginUser(
            @Valid @RequestBody LoginUserDTO loginUserDTO) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginUserDTO.getEmail(),
                        loginUserDTO.getPassword()
                )
        );

        UserDetails userDetails =
                userService.loadUserByUsername(loginUserDTO.getEmail());

        Set<Role> roles = userDetails.getAuthorities()
                .stream()
                .map(auth -> Role.valueOf(auth.getAuthority()))
                .collect(Collectors.toSet());

        String token = jwtUtil.generateToken(
                userDetails.getUsername(),
                roles
        );

        return ResponseEntity.ok(new AuthenticationResponse(token)); // ✅ FIX
    }

}
