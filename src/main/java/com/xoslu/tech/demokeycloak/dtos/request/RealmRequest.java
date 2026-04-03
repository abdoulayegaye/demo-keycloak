package com.xoslu.tech.demokeycloak.dtos.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RealmRequest {
    @NotBlank(message = "Le nom du realm est obligatoire")
    private String realm;
    private String displayName;
    private boolean enabled;
}
