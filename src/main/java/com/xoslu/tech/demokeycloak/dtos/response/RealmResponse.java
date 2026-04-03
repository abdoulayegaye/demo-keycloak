package com.xoslu.tech.demokeycloak.dtos.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RealmResponse {
    private String id;
    private String realm;
    private String displayName;
    private boolean enabled;
}
