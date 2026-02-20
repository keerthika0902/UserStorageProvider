package com.appsdeveloperblog.keycloak;
 

import org.keycloak.authentication.AuthenticationFlowContext;
import org.keycloak.authentication.Authenticator;
import org.keycloak.models.KeycloakSession;
import org.keycloak.models.RealmModel;
import org.keycloak.models.UserModel;
import jakarta.ws.rs.core.Response;
import java.util.List;

public class PostSelectionAuthenticator implements Authenticator {

    @Override
    public void authenticate(AuthenticationFlowContext context) {
        UserModel user = context.getUser();
        
        // 1. Fetch posts from your existing PostgreSQL/Service
        // Replace this with your actual logic (e.g., calling UsersApiLegacyService)
        List<String> posts = getPostsFromDatabase(user); 

        // 2. Decide if we need to show the screen
        if (posts == null || posts.size() <= 1) {
            // If only one post, auto-select it and move on
            if (posts != null && !posts.isEmpty()) {
                context.getAuthenticationSession().setUserSessionNote("SELECTED_POST", posts.get(0));
            }
            context.success();
            return;
        }

        // 3. Challenge the user with the Freemarker template (select-post.ftl)
        Response challenge = context.form()
                .setAttribute("posts", posts)
                .createForm("select-post.ftl");
        
        context.challenge(challenge);
    }

    @Override
    public void action(AuthenticationFlowContext context) {
        // 4. Capture the selection from the form post
		/*
		 * String selectedPost =
		 * context.getHttpRequest().getDecodedFormParameters().getFirst("post");
		 * 
		 * if (selectedPost == null || selectedPost.isEmpty()) { // If they didn't
		 * select anything, show the form again with an error authenticate(context);
		 * return; }
		 * 
		 * // 5. Store the selection in the User Session // This is what the Protocol
		 * Mapper will look for to put in the Token
		 * context.getAuthenticationSession().setUserSessionNote("SELECTED_POST",
		 * selectedPost);
		 * 
		 * context.success();
		 */
    	context.success();
    }

    private List<String> getPostsFromDatabase(UserModel user) {
        // Logic to fetch roles/posts from your Postgres via your Service
        // Example: return List.of("Manager", "Accountant", "Developer");
        return List.of("Post A", "Post B"); 
    }

    @Override
    public boolean requiresUser() { return true; }

    @Override
    public boolean configuredFor(KeycloakSession session, RealmModel realm, UserModel user) { return true; }

    @Override
    public void setRequiredActions(KeycloakSession session, RealmModel realm, UserModel user) {}

    @Override
    public void close() {}
}
