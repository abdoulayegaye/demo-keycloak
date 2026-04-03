package com.xoslu.tech.demokeycloak.controllers;

import com.xoslu.tech.demokeycloak.dtos.request.AuthRequest;
import com.xoslu.tech.demokeycloak.feign.KeycloakAuthService;
import com.xoslu.tech.demokeycloak.feign.KeycloakTokenResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/authenticate")
@RequiredArgsConstructor
@Slf4j
public class AuthController {
    private final KeycloakAuthService keycloakAuthService;

    @PostMapping
    public KeycloakTokenResponse login(@RequestBody @Valid AuthRequest authRequest) {
        log.info("Received request to authenticate user {}", authRequest);
        return keycloakAuthService.login(authRequest.getUsername(), authRequest.getPassword());
    }
}
