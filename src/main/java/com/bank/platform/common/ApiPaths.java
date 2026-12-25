package com.bank.platform.common;

public final class ApiPaths {

    private ApiPaths() {}

    private static final String BASE = "/api";

    public static final class Users {
        public static final String ROOT = BASE + "/users";
        public static final String CREATE = "/new-user";
    }

    public static final class Customers {
        public static final String ROOT = BASE + "/customer";
        public static final String CREATE = "/new-customer";
    }

    public static final class Auth {
        public static final String ROOT = BASE + "/auth";
        public static final String LOGIN = "/login";
    }

    public static final String[] PUBLIC = {
            Auth.ROOT + Auth.LOGIN,
            BASE + "/public/**"
    };
}