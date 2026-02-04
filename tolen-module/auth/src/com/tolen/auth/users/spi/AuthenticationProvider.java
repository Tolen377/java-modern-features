package com.tolen.auth.users.spi;
import com.tolen.model.auth.User;

public interface AuthenticationProvider {

    public boolean authenticate(User user);


}
