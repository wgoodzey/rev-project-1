package com.revature.planetarium.systemtest.utils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collection;
import java.util.Set;

public class Validation {
    private static final int MAX_NAME_LENGTH = 30;
    private static final String VALID_NAME_PATTERN = "[a-zA-Z0-9 _-]+";
    private static final Set<String> RESERVED_NAMES = Set.of("Earth", "Mars", "Luna", "Titan");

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

        String trimmedName = celestialObject.trim();

        if (isReservedName(trimmedName)) {
            return false;
        }

        if (existingNames == null || existingNames.isEmpty()) {
            return true;
        }

        return existingNames.stream().noneMatch(existingName -> existingName.equals(trimmedName));
    }

    public static boolean isReservedName(String celestialObject) {
        if (celestialObject == null) {
            return false;
        }

        return RESERVED_NAMES.contains(celestialObject.trim());
    }

    // SQLite Database Validation Tests
    public static boolean doesCelestialObjectExist(Connection connection, String celestialObject, String name) throws SQLException {
        String validatedTableName = getTableNameForCelestialObject(celestialObject);
        String sql = "SELECT COUNT(*) FROM " + validatedTableName + " WHERE name = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, name);

            try (ResultSet resultSet = statement.executeQuery()) {
                return resultSet.next() && resultSet.getInt(1) > 0;
            }
        }
    }

    public static boolean doesDuplicateNamesExist(Connection connection, String celestialObject) throws SQLException {
        String validatedTableName = getTableNameForCelestialObject(celestialObject);
        String sql = "SELECT name FROM " + validatedTableName + " GROUP BY name HAVING COUNT(*) > 1";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            try (ResultSet resultSet = statement.executeQuery()) {
                return resultSet.next();
            }
        }
    }

    private static String getTableNameForCelestialObject(String celestialObject) {
        switch (celestialObject) {
            case "planet":
                return "planets";
            case "moon":
                return "moons";
            default:
                throw new IllegalArgumentException("Unexpected celestial object: " + celestialObject);
        }
    }

    private static boolean hasValidLength(String celestialObject) {
        return !celestialObject.isEmpty() && celestialObject.length() <= MAX_NAME_LENGTH;
    }

    private static boolean hasValidCharacters(String celestialObject) {
        return celestialObject.matches(VALID_NAME_PATTERN);
    }
}
