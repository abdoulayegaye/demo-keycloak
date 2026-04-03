package com.xoslu.tech.demokeycloak.feign;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

@Service
@RequiredArgsConstructor
@Slf4j
public class KeycloakAuthService {

    private final KeycloakFeignClient feignClient;
    private final KeycloakProperties keycloakProperties;

    public KeycloakTokenResponse login(String username, String password) {
        log.info("Login using Keycloak Feign Client");
        log.info("Username: {}", username);
        log.info("Password: {}", password);
        log.info("Client ID: {}", keycloakProperties.getClientId());
        log.info("Client Secret: {}", keycloakProperties.getClientSecret());

        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
        formData.add("grant_type", "password");
        formData.add("username", username);
        formData.add("password", password);
        formData.add("client_id", keycloakProperties.getClientId());
        formData.add("client_secret", keycloakProperties.getClientSecret());

        return feignClient.getToken(formData);
    }
}
