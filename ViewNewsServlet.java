package com.news.servlet;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.*;
import java.util.*;

public class ViewNewsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
    throws ServletException, IOException {

        List<News> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();
            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM news");

            while(rs.next()) {
                News n = new News();
                n.setId(rs.getInt("id"));
                n.setTitle(rs.getString("title"));
                n.setContent(rs.getString("content"));
                n.setAuthor(rs.getString("author"));
                list.add(n);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        req.setAttribute("newsList", list);
        req.getRequestDispatcher("viewNews.jsp").forward(req, res);
    }
}