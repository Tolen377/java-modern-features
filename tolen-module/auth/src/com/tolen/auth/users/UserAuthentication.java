package com.tolen.auth.users;

import com.tolen.auth.impl.UserAuthenticationService;
import com.tolen.auth.users.spi.AuthenticationProvider;
import com.tolen.model.auth.User;

import java.util.ServiceLoader;

public class UserAuthentication {

    @Deprecated
    private final UserAuthenticationService service = new UserAuthenticationService();

    private final AuthenticationProvider provider;

    public UserAuthentication() {
        this.provider = ServiceLoader.load(AuthenticationProvider.class)
                .findFirst().orElseThrow();
    }

    public boolean authenticate(User user) {
        return provider.authenticate(user);
    }
}
