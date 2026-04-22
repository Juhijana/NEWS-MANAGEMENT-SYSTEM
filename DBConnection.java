package com.news.servlet;

import java.sql.*;

public class DBConnection {

    public static Connection getConnection() {

        Connection con = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/news_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
                "root",
                "4566710juhi@"   // 🔴 SAME as TestDB
            );

            System.out.println("✅ DB Connected in Servlet");

        } catch(Exception e) {
            System.out.println("❌ DB FAILED in Servlet");
            e.printStackTrace();
        }

        return con;
    }
}