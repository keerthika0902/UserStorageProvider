package com.appsdeveloperblog.keycloak;

import org.keycloak.component.ComponentModel;
import org.keycloak.credential.CredentialInput;
import org.keycloak.credential.CredentialInputValidator;
import org.keycloak.models.KeycloakSession;
import org.keycloak.models.RealmModel;
import org.keycloak.models.UserModel;
import org.keycloak.storage.UserStorageProvider;
import org.keycloak.storage.user.UserLookupProvider;

public class CustomUserStorageProvider implements UserStorageProvider, UserLookupProvider, CredentialInputValidator {

private KeycloakSession session;
private ComponentModel model;

public CustomUserStorageProvider(KeycloakSession session, ComponentModel model) {
    this.session = session;
    this.model = model;
}

 

@Override
public boolean isValid(RealmModel realm, UserModel user, CredentialInput input) {
    // Validate password via Spring Boot API
	return false;
}

@Override
public void close() {
	
	
}

@Override
public boolean supportsCredentialType(String credentialType) {
	// TODO Auto-generated method stub
	return false;
}

@Override
public boolean isConfiguredFor(RealmModel realm, UserModel user, String credentialType) {
	// TODO Auto-generated method stub
	return false;
}

@Override
public UserModel getUserById(RealmModel realm, String id) {
	// TODO Auto-generated method stub
	return null;
}

@Override
public UserModel getUserByUsername(RealmModel realm, String username) {
	// TODO Auto-generated method stub
	return null;
}

@Override
public UserModel getUserByEmail(RealmModel realm, String email) {
	// TODO Auto-generated method stub
	return null;
}
}