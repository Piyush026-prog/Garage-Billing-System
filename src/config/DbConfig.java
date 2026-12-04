
package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DbConfig {

    private static final String URL =
            System.getenv().getOrDefault(
                    "GARAGE_DB_URL",
                    "jdbc:mysql://localhost:3306/garage"
            );

    private static final String USER =
            System.getenv().getOrDefault("GARAGE_DB_USER", "root");

    private static final String PASSWORD =
            System.getenv().getOrDefault("GARAGE_DB_PASSWORD", "");

    private DbConfig() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
