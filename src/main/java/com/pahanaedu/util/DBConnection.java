package com.pahanaedu.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.io.InputStream;

public class DBConnection {
    private static String jdbcURL;
    private static String jdbcUsername;
    private static String jdbcPassword;
    private static String jdbcDriver;

    static {
        try (InputStream input = DBConnection.class.getClassLoader().getResourceAsStream("database.properties")) {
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

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
    }
}

