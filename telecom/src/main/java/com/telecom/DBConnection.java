package com.telecom;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String HOST =
            System.getenv("DB_HOST");

    private static final String DATABASE =
            System.getenv("DB_NAME");

    private static final String USER =
            System.getenv("DB_USER");

    private static final String PASSWORD =
            System.getenv("DB_PASSWORD");

    private static final String URL =
            "jdbc:mariadb://"
            + HOST
            + ":3306/"
            + DATABASE;

    public static Connection getConnection()
            throws Exception {

        Class.forName("org.mariadb.jdbc.Driver");

        return DriverManager.getConnection(
                URL,
                USER,
                PASSWORD
        );
    }
}
