module com.tolen.ldap.auth {
    requires com.tolen.auth;
    provides com.tolen.auth.users.spi.AuthenticationProvider
            with com.tolen.ldap.auth.LdapAuthenticationProvider;
}