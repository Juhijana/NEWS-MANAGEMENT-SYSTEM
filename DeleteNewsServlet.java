package com.news.servlet;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.sql.*;

public class DeleteNewsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
    throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM news WHERE id=?"
            );

            ps.setInt(1, id);
            ps.executeUpdate();

            res.sendRedirect("viewNews.jsp");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}