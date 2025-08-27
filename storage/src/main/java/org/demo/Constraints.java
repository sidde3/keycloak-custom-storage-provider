package org.demo;

public class Constraints {
    public static final String PROVIDER_ID = "rest-user-storage";
    public static final String HELPER_TEXT = "Example REST User Storage Provider";
    public static final String BASE_URL = "baseUrl";
    public static final String BASE_HELPER_TEXT = "API for validating user existance";
    public static final String BASE_API = "http://localhost:9080/v1";
    public static final String BASE_API_LABEL = "Validate API";
    public static final String AUTH_URL = "authUrl";
    public static final String AUTH_HELPER_TEXT = "API for validating user credential";
    public static final String AUTH_API = "http://localhost:9080/v1/auth";
    public static final String AUTH_API_LABEL = "Auth API";

    public static final String TENANT_ID = "tenantId";
    public static final String TENANT_LABEL = "Tanent ID";
    public static final String TENANT_HELPER_TEXT = "Tenant Id for tenancy specific segregation";
    public static final String TOKEN_URL = "tokenUrl";
    public static final String TOKEN_API_LABEL = "Token Endpoint";
    public static final String TOKEN_API_HELPER_TEXT = "Token API for validating user credential";
    public static final String DEFAULT_TOKEN_URL = "http://localhost:8080/realms/demo/protocol/openid-connect/token";
    public static final String CLIENT_ID = "clientId";
    public static final String CLIENT_ID_LABEL = "Client ID";
    public static final String CLIENT_ID_HELPER_TEXT = "Client ID to use for password grant (as configured in the realm)";
    public static final String CLIENT_SECRET = "clientSecret";
    public static final String CLIENT_SECRET_LABEL = "Client Secret";
    public static final String CLIENT_SECRET_HELPER_TEXT = "Client secret for confidential client (optional)";
}
