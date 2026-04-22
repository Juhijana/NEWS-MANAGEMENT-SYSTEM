package com.news.servlet;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.*;

public class EditNewsServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
    throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        String title = req.getParameter("title");
        String content = req.getParameter("content");
        String author = req.getParameter("author");

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "UPDATE news SET title=?, content=?, author=? WHERE id=?"
            );

            ps.setString(1, title);
            ps.setString(2, content);
            ps.setString(3, author);
            ps.setInt(4, id);

            ps.executeUpdate();

            res.sendRedirect("ViewNewsServlet");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}