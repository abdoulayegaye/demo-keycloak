package com.xoslu.tech.demokeycloak.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@FeignClient(
        name = "keycloak-client",
        url = "${keycloak.auth-server-url}" //http://localhost:9090
)
public interface KeycloakFeignClient {

    @PostMapping(
            value = "/realms/${keycloak.realm}/protocol/openid-connect/token",
            consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE
    )
    KeycloakTokenResponse getToken(@RequestBody MultiValueMap<String, String> params);
}
