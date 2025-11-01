package com.rideswift.Validator;

import raven.toast.Notifications;

public class Validator {

    private final static String usernameRegex = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d_@#]{6,20}$";
    private final static String passwordRegex = "^[a-zA-Z0-9_@#]{6,20}$";

    public static boolean isUsernameValid(String username) {

        if (username.isBlank()) {
            Notifications.getInstance().show(
                    Notifications.Type.ERROR,
                    Notifications.Location.TOP_CENTER,
                    3000,
                    "Username cannot be empty");
            return false;
        } else if (!username.matches(usernameRegex)) {
            Notifications.getInstance().show(
                    Notifications.Type.ERROR,
                    Notifications.Location.TOP_CENTER,
                    3000,
                    "Username format is incorrect");
        }

        return true;
    }

    public static boolean isPasswordValid(String password) {

        if (password.isBlank()) {
            Notifications.getInstance().show(
                    Notifications.Type.ERROR,
                    Notifications.Location.TOP_CENTER,
                    3000,
                    "Password cannot be empty");
            return false;

        } else if (!password.matches(passwordRegex)) {
            Notifications.getInstance().show(
                    Notifications.Type.ERROR,
                    Notifications.Location.TOP_CENTER,
                    3000,
                    "Password format is incorrect");
        }

        return true;
    }

}
