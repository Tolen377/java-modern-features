module com.tolen.saml.auth {
    requires com.tolen.auth;
    provides com.tolen.auth.users.spi.AuthenticationProvider
            with com.tolen.saml.auth.SamlAuthenticationProvider;
}