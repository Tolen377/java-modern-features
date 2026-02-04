package com.tolen.ldap.auth;

import com.tolen.auth.users.spi.AuthenticationProvider;
import com.tolen.model.auth.User;

public class LdapAuthenticationProvider implements AuthenticationProvider {
    @Override
    public boolean authenticate(User user) {
        System.out.println("Authenticating using LDAP");
        if (user.username() == null || user.password() == null)
            throw new IllegalArgumentException("Credenciales nulas");

        return user.username().equals("tolen") &&
                user.password().equals("Tolen377.");
    }
}
