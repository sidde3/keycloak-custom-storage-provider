package org.demo.services;

import jakarta.ws.rs.core.HttpHeaders;
import lombok.extern.slf4j.Slf4j;
import org.keycloak.broker.provider.util.SimpleHttp;
import org.keycloak.component.ComponentModel;
import org.keycloak.credential.LegacyUserCredentialManager;
import org.keycloak.models.KeycloakSession;
import org.keycloak.models.RealmModel;
import org.keycloak.models.SubjectCredentialManager;
import org.keycloak.models.UserModel;
import org.keycloak.storage.adapter.AbstractUserAdapter;
import org.keycloak.storage.adapter.AbstractUserAdapterFederatedStorage;
import org.keycloak.utils.MediaType;
import org.demo.model.RequestModel;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Slf4j
public class UserAuthenticationService {
    private static UserAuthenticationService service;
    protected Map<String, UserModel> users = new HashMap<>();

    private UserAuthenticationService() {
    }

    public static UserAuthenticationService getInstance() {
        if (service == null) {
            service = new UserAuthenticationService();
        }
        return service;
    }

    public UserModel createAdapter(KeycloakSession session, RealmModel realm, ComponentModel model, String username) {
        return new AbstractUserAdapterFederatedStorage(session, realm, model) {
            @Override
            public String getUsername() {
                return username;
            }

            @Override
            public void setUsername(String username) {
                UserModel model = session.users().getUserByUsername(realm, username);
                users.put(username,model);
            }
        };
    }

    public boolean isExists(KeycloakSession session, String url, String username) {
        try {
            SimpleHttp.Response response = SimpleHttp
                    .doGet(url, session)
                    .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON)
                    .acceptJson()
                    .asResponse();
            log.info("Status [{}]", response.getStatus());
            if (response.getStatus() == 200) {
                return Boolean.valueOf(response.asString());
            }
        } catch (IOException e) {
            log.error(e.getMessage());
            return false;
        }
        return false;
    }

        /*public boolean isValid (KeycloakSession session, RequestModel model, String url){
            try {
                SimpleHttp.Response response = SimpleHttp
                        .doPost(url, session)
                        .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON)
                        .json(model)
                        .acceptJson()
                        .asResponse();
                log.info("Status [{}]", response.getStatus());
                if (response.getStatus() == 200) {
                    return Boolean.valueOf(response.asString());
                }
            } catch (IOException e) {
                log.error(e.getMessage());
                return false;
            }
            return false;
        }*/

    public boolean authenticateViaPasswordGrant(KeycloakSession session,
                                                String tokenUrl,
                                                String clientId,
                                                String clientSecret,
                                                String username,
                                                String password, String tenantId) {

        if (tokenUrl == null || tokenUrl.isEmpty()) {
            log.error("Token URL not configured");
            return false;
        }

        try {
            SimpleHttp request = SimpleHttp.doPost(tokenUrl, session)
                    .header(HttpHeaders.CONTENT_TYPE, "application/x-www-form-urlencoded")
                    .param("grant_type", "password") // fixed
                    .param("scope","openid")
                    .param("username", username == null ? "" : username)
                    .param("password", password == null ? "" : password);

            if (clientId != null && !clientId.isEmpty()) {
                request.param("client_id", clientId);
            }
            if (clientSecret != null && !clientSecret.isEmpty()) {
                request.param("client_secret", clientSecret);
            }

            SimpleHttp.Response response = request.asResponse();
            log.info("Password grant status [{}] for user [{}] against {}", response.getStatus(), username, tokenUrl);

            if (response.getStatus() == 200) {
                // Optionally parse response.asString() to extract access_token
                return true;
            } else {
                log.warn("Password grant failed (status {}): {}", response.getStatus(), response.asString());
                return false;
            }
        } catch (IOException e) {
            log.error("Password grant request failed: {}", e.getMessage());
            return false;
        }
    }
}
