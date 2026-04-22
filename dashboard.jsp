<%@ page contentType="text/html; charset=UTF-8" %>


<%@ page import="java.sql.*" %>
<%@ include file="navbar.jsp" %>
<link rel="stylesheet" href="css/style.css">

<div class="container">
    <h2>📊 Dashboard</h2>

    <%
    int totalNews = 0;

    try {
        Connection con = com.news.servlet.DBConnection.getConnection();
        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM news");
        if(rs.next()) {
            totalNews = rs.getInt(1);
        }

    } catch(Exception e) {
        e.printStackTrace();
    }
    %>

    <div style="display:flex; gap:20px;">

        <div class="card">
            <h3>Total News</h3>
            <h1><%= totalNews %></h1>
        </div>

        <div class="card">
            <h3>Welcome</h3>
            <p>Admin Panel Active ✅</p>
        </div>

    </div>
<h3>📌 Recent Activity</h3>

<%
try {
    Connection con = com.news.servlet.DBConnection.getConnection();
    Statement st = con.createStatement();

    ResultSet rs = st.executeQuery(
        "SELECT title, author, created_at FROM news ORDER BY created_at DESC LIMIT 5"
    );

    while(rs.next()) {
%>

<div class="card">
    <b><%= rs.getString("title") %></b><br>
    <small>
        Added by <%= rs.getString("author") %> 
        on <%= rs.getString("created_at") %>
    </small>
</div>

<%
    }
} catch(Exception e) {
    e.printStackTrace();
}
%>
</div>
