package com.xoslu.tech.demokeycloak.services;

import com.xoslu.tech.demokeycloak.client.RealmAdminClient;
import com.xoslu.tech.demokeycloak.dtos.request.RealmRequest;
import com.xoslu.tech.demokeycloak.dtos.response.RealmResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.catalina.Realm;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class RealmService {

    private final RealmAdminClient realmAdminClient;

    public void createRealm(String token, RealmRequest realmRequest) {
        realmAdminClient.createRealm(token, realmRequest);
    }

    public List<RealmResponse> findAll(String token) {
        return realmAdminClient.getAllRealms(token);
    }

}
