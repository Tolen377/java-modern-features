package com.tolen.mobile.client;

import com.tolen.auth.impl.UserAuthenticationService;
import com.tolen.auth.users.UserAuthentication;
import com.tolen.model.auth.User;

public class MobileApp {
    public static void main(String[] args) {

        var auth = new UserAuthentication();
        System.out.println(auth.authenticate(new User("tolen", "Tolen377.")));

        var authSource = new UserAuthenticationService();
        System.out.println(authSource.authenticate("fojedac", "Coltomex123"));

    }
}
