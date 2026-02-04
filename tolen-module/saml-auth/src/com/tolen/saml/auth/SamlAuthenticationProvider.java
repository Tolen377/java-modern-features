package com.tolen.saml.auth;

import com.tolen.auth.users.spi.AuthenticationProvider;
import com.tolen.model.auth.User;

public class SamlAuthenticationProvider implements AuthenticationProvider {

    @Override
    public boolean authenticate(User user) {
        System.out.println("Authenticating using SAML");
        if (user.username() == null || user.password() == null)
            throw new IllegalArgumentException("Credenciales nulas");

        return user.username().equals("tolen") &&
                user.password().equals("Tolen377.");
    }

}
