package com.xoslu.tech.demokeycloak.controllers;

import com.xoslu.tech.demokeycloak.dtos.request.RealmRequest;
import com.xoslu.tech.demokeycloak.dtos.response.RealmResponse;
import com.xoslu.tech.demokeycloak.services.RealmService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/realms")
@Tag(name = "Realms", description = "Gestion des realms Keycloak")
@RequiredArgsConstructor
public class RealmController {

    private final RealmService realmService;

    @PostMapping
    @Operation(summary = "Créer un nouveau realm")
    public ResponseEntity<Void> create(
            @RequestHeader("Authorization") String token,
            @RequestBody @Valid RealmRequest realmRequest
    ) {
        realmService.createRealm(token, realmRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(null);
    }

    @GetMapping
    @Operation(summary = "Lister tous les realms")
    public ResponseEntity<List<RealmResponse>> findAll(@RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(realmService.findAll(token));
    }
}
