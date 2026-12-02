package com.revature.utils;

<<<<<<< Updated upstream
import java.util.Collection;
=======
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collection;
import java.util.Set;
>>>>>>> Stashed changes

public class Validation {
    private static final int MIN_NAME_LENGTH = 1;
    private static final int MAX_NAME_LENGTH = 30;
    private static final String VALID_NAME_PATTERN = "[a-zA-Z0-9 _-]+";
<<<<<<< Updated upstream
=======
    private static final Set<String> RESERVED_NAMES = Set.of("Earth", "Mars", "Luna", "Titan");
>>>>>>> Stashed changes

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

<<<<<<< Updated upstream
=======
        String trimmedName = celestialObject.trim();

        if (isReservedName(trimmedName)) {
            return false;
        }

>>>>>>> Stashed changes
        if (existingNames == null || existingNames.isEmpty()) {
            return true;
        }

<<<<<<< Updated upstream
        String trimmedName = celestialObject.trim();

        return existingNames.stream().noneMatch(existingName -> existingName.equals(trimmedName));
    }

=======
        return existingNames.stream().noneMatch(existingName -> existingName.equals(trimmedName));
    }

    public static boolean isReservedName(String celestialObject) {
        if (celestialObject == null) {
            return false;
        }

        return RESERVED_NAMES.contains(celestialObject.trim());
    }

    public static boolean doesPlanetExist(Connection connection, String planetName) throws SQLException {
        String sql = "SELECT COUNT(*) FROM planets WHERE name = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, planetName);

            try (ResultSet resultSet = statement.executeQuery()) {
                return resultSet.next() && resultSet.getInt(1) > 0;
            }
        }
    }

    public static boolean doesMoonExist(Connection connection, String moonName) throws SQLException {
        String sql = "SELECT COUNT(*) FROM moons WHERE name = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, moonName);

            try (ResultSet resultSet = statement.executeQuery()) {
                return resultSet.next() && resultSet.getInt(1) > 0;
            }
        }
    }

    public static boolean doesDuplicateNamesExist(Connection connection, String tableName) throws SQLException {
        String sql = "SELECT name FROM ? GROUP BY name HAVING COUNT(*) > 1";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, tableName);

            try (ResultSet resultSet = statement.executeQuery()) {
                return resultSet.next();
            }
        }
    }

    public static boolean doesColumnHaveUniqueConstraint(Connection connection, String tableName, String columnName) throws SQLException {
        String sql = "PRAGMA index_list(?)";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, tableName);

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                boolean uniqueIndex = resultSet.getInt("unique") == 1;

                if (!uniqueIndex) {
                    continue;
                }

                String indexName = resultSet.getString("name");

                if (doesUniqueIndexContainColumn(connection, indexName, columnName)) {
                    return true;
                }
            }
        }

        return false;
    }

    private static boolean doesUniqueIndexContainColumn(Connection connection, String indexName, String columnName) throws SQLException {
        String sql = "PRAGMA index_info(?)";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, indexName);

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                String indexColumnName = resultSet.getString("name");

                if (indexColumnName.equals(columnName)) {
                    return true;
                }
            }
        }

        return false;
    }

>>>>>>> Stashed changes
    private static boolean hasValidLength(String celestialObject) {
        return celestialObject.length() >= MIN_NAME_LENGTH && celestialObject.length() <= MAX_NAME_LENGTH;
    }

    private static boolean hasValidCharacters(String celestialObject) {
        return celestialObject.matches(VALID_NAME_PATTERN);
    }
}
