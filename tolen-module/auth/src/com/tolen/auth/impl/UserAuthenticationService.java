package com.tolen.auth.impl;

@Deprecated
public class UserAuthenticationService {

    public boolean authenticate(String username, String password) {
        if (username == null || password == null)
            throw new IllegalArgumentException("Credenciales nulas");

        return username.equals("tolen") && password.equals("Tolen377.");
    }


}
