module com.tolen.auth {
    uses com.tolen.auth.users.spi.AuthenticationProvider;


    requires transitive com.tolen.model;
    exports com.tolen.auth.users;
    exports com.tolen.auth.users.spi;
    exports  com.tolen.auth.impl to com.tolen.client, com.tolen.mobile.client;

}