package com.tolen.client;

import com.tolen.auth.impl.UserAuthenticationService;
import com.tolen.auth.users.UserAuthentication;
import com.tolen.model.auth.User;

//Stronger encaptulation module
public class WebClient {

    public static void main(String[] args) {

        var auth = new UserAuthentication();

        System.out.println(auth.authenticate(new User("tolen", "Tolen377.")));
        System.out.println(auth.authenticate(new User("tolen", "Tolen377")));

        //var authSource = new UserAuthenticationService();
        //System.out.println(authSource.authenticate("fojedac", "Coltomex123"));

        //System.out.println(auth.authenticate(null, null));

    }
}
