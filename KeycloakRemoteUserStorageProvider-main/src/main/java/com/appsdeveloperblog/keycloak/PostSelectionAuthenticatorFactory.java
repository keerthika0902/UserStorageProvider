package com.appsdeveloperblog.keycloak;

 
import org.keycloak.Config;
import org.keycloak.authentication.Authenticator;
import org.keycloak.authentication.AuthenticatorFactory;
import org.keycloak.models.AuthenticationExecutionModel;
import org.keycloak.models.KeycloakSession;
import org.keycloak.models.KeycloakSessionFactory;
import org.keycloak.provider.ProviderConfigProperty;

import java.util.List;

public class PostSelectionAuthenticatorFactory implements AuthenticatorFactory {

    public static final String PROVIDER_ID = "post-selection-authenticator";

    @Override
    public String getId() {
        return PROVIDER_ID;
    }

    @Override
    public String getDisplayType() {
        return "Post/Role Selection Screen";
    }

    @Override
    public String getHelpText() {
        return "Forces user to select a specific Post (Charge) if multiple are assigned.";
    }

    @Override
    public String getReferenceCategory() {
        return "post-selection";
    }

    @Override
    public boolean isConfigurable() {
        return false; // Set to true if you want to add admin UI settings
    }

    @Override
    public AuthenticationExecutionModel.Requirement[] getRequirementChoices() {
        return REQUIREMENT_CHOICES;
    }

    @Override
    public boolean isUserSetupAllowed() {
        return false;
    }

    @Override
    public Authenticator create(KeycloakSession session) {
        // Return your Authenticator implementation
        return new PostSelectionAuthenticator(); 
    }

    @Override
    public void init(Config.Scope config) { }

    @Override
    public void postInit(KeycloakSessionFactory factory) { }

    @Override
    public void close() { }

    @Override
    public List<ProviderConfigProperty> getConfigProperties() {
        return null;
    }
}
