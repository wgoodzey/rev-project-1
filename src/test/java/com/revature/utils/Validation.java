package com.revature.utils;

import java.util.Collection;

public class Validation {
    private static final int MIN_NAME_LENGTH = 1;
    private static final int MAX_NAME_LENGTH = 30;
    private static final String VALID_NAME_PATTERN = "[a-zA-Z0-9 _-]+";

    public static boolean isValidName(String celestialObject) {
        if (celestialObject == null) {
            return false;
        }

        String trimmedName = celestialObject.trim();

        return hasValidLength(trimmedName) && hasValidCharacters(trimmedName);
    }

    public static boolean isUniqueName(String celestialObject, Collection<String> existingNames) {
        if (!isValidName(celestialObject)) {
            return false;
        }

        if (existingNames == null || existingNames.isEmpty()) {
            return true;
        }

        String trimmedName = celestialObject.trim();

        return existingNames.stream().noneMatch(existingName -> existingName.equals(trimmedName));
    }

    private static boolean hasValidLength(String celestialObject) {
        return celestialObject.length() >= MIN_NAME_LENGTH && celestialObject.length() <= MAX_NAME_LENGTH;
    }

    private static boolean hasValidCharacters(String celestialObject) {
        return celestialObject.matches(VALID_NAME_PATTERN);
    }
}
