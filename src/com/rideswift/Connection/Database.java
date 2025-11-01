package com.rideswift.Connection;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Database {

    private static  Connection connection;

    private static final String DATABSEURL = "jdbc:mysql://localhost:3306/******";
    private static final String PASSWORD = "******";
    private static final String USER = "root";

    public static synchronized Connection getConnection() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");
            if (Database.connection == null) {
                Database.connection = DriverManager.getConnection(Database.DATABSEURL,
                        Database.USER, Database.PASSWORD);
            }

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("error found! " + e);
        }

        return connection;
    }

    public static ResultSet executeQuery(String query) throws SQLException {
        return getConnection().createStatement().executeQuery(query);
    }

    public static boolean executeUpdate(String query) {
        try {

            getConnection().createStatement().executeUpdate(query);
            return true;
        } catch (SQLException e) {
            System.out.println("Query error " + e);
        }

        return false;
    }

}
