package com.ImputationProject.model;

public class AuthenticationResponse {
	
	private  String token;
    private  String role;
    private  User user;



    public AuthenticationResponse(String token,String role) {
        this.token = token;
        this.role=role;
    }
    public AuthenticationResponse(String token,String type,User user) {
        this.token = token;
        this.role=type;
        this.user=user;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getRole() {
        return role;
    }

    public void setType(String role) {
        this.role = role;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

}
