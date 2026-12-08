package br.rocket.sistema.security.entities;

/**
 * 
 * @author nckz06_
 */

public class AuthResponse {
    
    private String email;
    private String accessToken;
    private String roles;

    public AuthResponse() {
    }

    public AuthResponse(String email, String accessToken, String roles) {
        this.email = email;
        this.accessToken = accessToken;
        this.roles = roles;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getRoles() {
        return roles;
    }

    public void setRoles(String roles) {
        this.roles = roles;
    }
    
}
