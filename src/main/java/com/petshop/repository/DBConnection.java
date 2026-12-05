package com.petshop.repository;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    //link to connect to database petshop_db run on port 5432
    private static final String URL = "jdbc:postgresql://localhost:5432/petshop_db";
    private static final String USER = "postgres";
    private static final String PASSWORD = "Vhnstudent=2024";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void main(String[] args) {
        System.out.println("Checking connection with PostgreSQL...");
        try (Connection conn = getConnection()) {
            if (conn != null) {
                System.out.println("Connected to database petshop_db succeed!");
            }
        } catch (SQLException e) {
            System.out.println("Connection error: " + e.getMessage());
        }
    }
}
