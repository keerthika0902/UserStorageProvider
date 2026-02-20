package com.appsdeveloperblog.keycloak;

import java.io.IOException;

import org.keycloak.broker.provider.util.SimpleHttp;
import org.keycloak.models.KeycloakSession;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.ws.rs.PathParam;

public class UsersApiLegacyService {
	KeycloakSession session;

	public UsersApiLegacyService(KeycloakSession session) {
		this.session = session;
	}

	//private static final Logger LOG = Logger.getLogger(UsersApiLegacyService.class);
 
	
	User getUserByUserName(String username) {
		try { 
			return SimpleHttp.doGet("http://localhost:8888/hrms/api/users/getUser" + username, this.session).asJson(User.class);
		} catch (IOException e) {
		e.printStackTrace();
		}
		return null;
	}

	VerifyPasswordResponse verifyUserPassword(@PathParam("username") String username, String password) {
		
		SimpleHttp simpleHttp = SimpleHttp.doPost("http://localhost:8888/hrms/api/users/verifyPassword" + username + "/verify-password",
				this.session);

		VerifyPasswordResponse verifyPasswordResponse = null;

		// Add the request parameters as a map
		simpleHttp.param("password", password);
		
		// Add any headers if needed
		simpleHttp.header("Content-Type", "application/x-www-form-urlencoded");

		try {
			String response = simpleHttp.asString();

			// Create an ObjectMapper instance
			ObjectMapper mapper = new ObjectMapper();

			// Convert the JSON string to a VerifyPasswordResponse object
			verifyPasswordResponse = mapper.readValue(response, VerifyPasswordResponse.class);

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return verifyPasswordResponse;
	}
}
