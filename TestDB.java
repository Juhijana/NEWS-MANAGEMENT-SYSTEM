package com.news.servlet;

public class TestDB {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            java.sql.Connection con =
                java.sql.DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/newsSystem?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
                    "root",
                    "4566710juhi@"
                );

            System.out.println("CONNECTED SUCCESSFULLY!");
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
