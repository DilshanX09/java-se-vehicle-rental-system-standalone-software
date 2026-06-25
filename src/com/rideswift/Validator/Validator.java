package com.rideswift.Validator;

public class Validator {

    private final static String usernameRegex = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d_@#]{6,20}$";
    private final static String passwordRegex = "^[a-zA-Z0-9_@#]{6,20}$";

    public static boolean isUsernameValid(String username) {
        if (username == null || username.isBlank()) {
            return false;
        }
        return username.matches(usernameRegex);
    }

    public static boolean isPasswordValid(String password) {
        if (password == null || password.isBlank()) {
            return false;
        }
        return password.matches(passwordRegex);
    }
}