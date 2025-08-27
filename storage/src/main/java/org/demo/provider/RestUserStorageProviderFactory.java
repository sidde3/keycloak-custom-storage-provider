package org.demo.provider;

import lombok.extern.slf4j.Slf4j;
import org.demo.Constraints;
import org.keycloak.Config;
import org.keycloak.component.ComponentModel;
import org.keycloak.models.KeycloakSession;
import org.keycloak.models.KeycloakSessionFactory;
import org.keycloak.provider.ProviderConfigProperty;
import org.keycloak.storage.UserStorageProviderFactory;

import java.util.Arrays;
import java.util.List;

@Slf4j
public class RestUserStorageProviderFactory implements UserStorageProviderFactory<RestUserStorageProvider> {

    @Override
    public RestUserStorageProvider create(KeycloakSession keycloakSession, ComponentModel componentModel) {
        log.info("{} instantiation {}", this.getClass().getName(), keycloakSession.getAttributes());
        return new RestUserStorageProvider(keycloakSession, componentModel);
    }

    @Override
    public void init(Config.Scope config) {
        log.info("{} init", this.getClass().getName());
    }

    @Override
    public String getId() {
        return Constraints.PROVIDER_ID;
    }

    @Override
    public String getHelpText() {
        return Constraints.HELPER_TEXT;
    }

    @Override
    public void postInit(KeycloakSessionFactory factory) {
        log.info("[{}] initialized...",this.getClass().getCanonicalName());
    }

    @Override
    public List<ProviderConfigProperty> getConfigProperties() {
        return Arrays.asList(
                //new ProviderConfigProperty(Constraints.BASE_URL, Constraints.BASE_API_LABEL, Constraints.BASE_HELPER_TEXT, ProviderConfigProperty.MAP_TYPE, ""),
                new ProviderConfigProperty(Constraints.TENANT_ID, Constraints.TENANT_LABEL, Constraints.TENANT_HELPER_TEXT, ProviderConfigProperty.MAP_TYPE, ""),
                new ProviderConfigProperty(Constraints.TOKEN_URL, Constraints.TOKEN_API_LABEL, Constraints.TOKEN_API_HELPER_TEXT, ProviderConfigProperty.STRING_TYPE, Constraints.DEFAULT_TOKEN_URL),
                new ProviderConfigProperty(Constraints.CLIENT_ID, Constraints.CLIENT_ID_LABEL, Constraints.CLIENT_ID_HELPER_TEXT, ProviderConfigProperty.STRING_TYPE, ""),
                new ProviderConfigProperty(Constraints.CLIENT_SECRET, Constraints.CLIENT_SECRET_LABEL, Constraints.CLIENT_SECRET_HELPER_TEXT , ProviderConfigProperty.PASSWORD, "")
        );
    }

}
