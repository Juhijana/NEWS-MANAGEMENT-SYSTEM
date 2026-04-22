package com.news.servlet;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.*;

public class AddNewsServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
    throws ServletException, IOException {

        String title = req.getParameter("title");
        String content = req.getParameter("content");
        String author = req.getParameter("author");

        try {
            Connection con = DBConnection.getConnection();

            if(con == null){
                throw new RuntimeException("DB Connection Failed!");
            }

            PreparedStatement ps = con.prepareStatement(
            	    "INSERT INTO news(title, content, author) VALUES (?, ?, ?)"
            	);

            	ps.setString(1, title);
            	ps.setString(2, content);
            	ps.setString(3, author);

            int i = ps.executeUpdate();

            if(i > 0){
            	res.sendRedirect("ViewNewsServlet");
            } else {
                PrintWriter out = res.getWriter();
                out.println("❌ Insert Failed");
            }

        } catch(Exception e) {
            e.printStackTrace();
            PrintWriter out = res.getWriter();
            out.println("Error: " + e.getMessage());
        }
    }
}