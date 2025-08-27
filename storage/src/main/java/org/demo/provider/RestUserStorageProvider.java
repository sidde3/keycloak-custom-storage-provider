package org.demo.provider;

import lombok.extern.slf4j.Slf4j;
import org.demo.Constraints;
import org.demo.model.RequestModel;
import org.demo.services.UserAuthenticationService;
import org.keycloak.component.ComponentModel;
import org.keycloak.credential.CredentialInput;
import org.keycloak.credential.CredentialInputValidator;
import org.keycloak.models.KeycloakSession;
import org.keycloak.models.RealmModel;
import org.keycloak.models.UserModel;
import org.keycloak.models.credential.PasswordCredentialModel;
import org.keycloak.storage.StorageId;
import org.keycloak.storage.UserStorageProvider;
import org.keycloak.storage.user.UserLookupProvider;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Slf4j
public class RestUserStorageProvider implements UserStorageProvider, UserLookupProvider,CredentialInputValidator{
    private ComponentModel model;
    private KeycloakSession session;
    private String validateUrl;
    private String authUrl;
    private String baseUrl;
    private String tokenUrl;
    private String clientId;
    private String clientSecret;
    private String tenantId;
    protected Map<String, UserModel> loadedUsers = new HashMap<>();
    public RestUserStorageProvider(KeycloakSession session, ComponentModel model){
        this.session = session;
        this.model = model;
        this.baseUrl = model.getConfig().getFirst(Constraints.BASE_URL);
        this.tokenUrl = model.getConfig().getFirst(Constraints.TOKEN_URL);
        //this.tenantId = model.getConfig().getFirst(Constraints.TENANT_ID);
        //this.tenantId = "hello";

        //this.tenantId = model.getConfig().get(Constraints.TENANT_ID).get(0);
        this.tenantId = "Hello";
        log.info("Map Configuration {}", tenantId );

        if (this.tokenUrl == null || this.tokenUrl.isEmpty()) {
            this.tokenUrl = Constraints.DEFAULT_TOKEN_URL;
        }
        this.clientId = model.getConfig().getFirst(Constraints.CLIENT_ID);
        this.clientSecret = model.getConfig().getFirst(Constraints.CLIENT_SECRET);
    }

    @Override
    public void close() {

    }

    @Override
    public boolean supportsCredentialType(String credentialType) {
        return credentialType.equals(PasswordCredentialModel.TYPE);
    }

    @Override
    public boolean isConfiguredFor(RealmModel realmModel, UserModel userModel, String s) {
        log.info("Validating existance [{}]",userModel.getUsername());
        //return UserAuthenticationService.getInstance().isExists(session, validateUrl+"/"+userModel.getUsername(),userModel.getUsername());
        return true;
    }

    @Override
    public boolean isValid(RealmModel realmModel, UserModel userModel, CredentialInput credentialInput) {
        log.info("Validating authentication [{}]",userModel.getUsername());
        //return UserAuthenticationService.getInstance().isValid(session,new RequestModel(userModel.getUsername(),credentialInput.getChallengeResponse()),authUrl);
        String password = credentialInput == null ? null : credentialInput.getChallengeResponse();
        return UserAuthenticationService.getInstance().authenticateViaPasswordGrant(
                session,
                tokenUrl,
                clientId,
                clientSecret,
                userModel.getUsername(),
                password,
                tenantId
        );
    }

    @Override
    public UserModel getUserById(RealmModel realm, String id) {
        StorageId storageId = new StorageId(id);
        String username = storageId.getExternalId();
        return getUserByUsername(realm, username);
    }

    @Override
    public UserModel getUserByUsername(RealmModel realm, String username) {
        UserModel adapter = loadedUsers.get(username);
        if (adapter == null) {
            adapter = UserAuthenticationService.getInstance().createAdapter(session,realm,model,username);
            loadedUsers.put(username,adapter);
        }
        return adapter;
    }

    @Override
    public UserModel getUserByEmail(RealmModel realm, String email) {
        return null;
    }
}
