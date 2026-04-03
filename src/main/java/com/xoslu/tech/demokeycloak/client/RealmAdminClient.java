package com.xoslu.tech.demokeycloak.client;

import com.xoslu.tech.demokeycloak.dtos.request.RealmRequest;
import com.xoslu.tech.demokeycloak.dtos.response.RealmResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(
        name = "realm-admin-client",
        url = "${keycloak.auth-server-url}"
)
public interface RealmAdminClient {

    @GetMapping("/admin/realms")
    List<RealmResponse> getAllRealms(@RequestHeader("Authorization") String token);

    @GetMapping("/admin/realms")
    void createRealm(@RequestHeader("Authorization") String token, @RequestBody RealmRequest realmRequest);
}
