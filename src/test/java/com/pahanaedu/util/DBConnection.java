package com.pahanaedu.util;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {
    private static String jdbcURL;
    private static String jdbcUsername;
    private static String jdbcPassword;
    private static String jdbcDriver;

    static {
        String resourceName = System.getProperty("env") != null && System.getProperty("env").equals("test")
                ? "database-test.properties" : "database.properties";
        try (InputStream input = DBConnection.class.getClassLoader().getResourceAsStream(resourceName)) {
            if (input == null) {
                throw new RuntimeException("Unable to find " + resourceName);
            }
            Properties prop = new Properties();
            prop.load(input);
            jdbcURL = prop.getProperty("db.url");
            jdbcUsername = prop.getProperty("db.username");
            jdbcPassword = prop.getProperty("db.password");
            jdbcDriver = prop.getProperty("db.driver");
            Class.forName(jdbcDriver);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}