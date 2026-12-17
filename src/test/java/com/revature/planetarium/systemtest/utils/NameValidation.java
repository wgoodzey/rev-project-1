package com.revature.planetarium.systemtest.utils;

public class NameValidation {
    public static boolean isValidName(String celestialObject) {
        if (celestialObject == null || celestialObject.isBlank()) {
            return false;
        }

        int trimmedLength = celestialObject.trim().length();

        return trimmedLength >= 1 && trimmedLength <= 30;
    }
}
