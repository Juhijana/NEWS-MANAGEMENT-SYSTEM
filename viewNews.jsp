<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.*,com.news.servlet.News" %>
<%@ include file="navbar.jsp" %>
<link rel="stylesheet" href="css/style.css">
<script src="js/script.js"></script>

<div class="container">
<h2>All News</h2>

<input type="text" id="search" placeholder="Search..." onkeyup="filterNews()">

<%
List<News> list = (List<News>) request.getAttribute("newsList");

for(News n : list){
%>

<div class="card">
    <h3><%= n.getTitle() %></h3>
    <p><%= n.getContent() %></p>
    <small>By <%= n.getAuthor() %></small><br><br>

    <a href="editNews.jsp?id=<%= n.getId() %>">✏ Edit</a> |
    <a href="DeleteNewsServlet?id=<%= n.getId() %>" onclick="return confirmDelete()">❌ Delete</a>
</div>

<% } %>

</div>

<script>
function filterNews() {
    let input = document.getElementById("search").value.toLowerCase();
    let cards = document.getElementsByClassName("card");

    for (let i = 0; i < cards.length; i++) {
        let text = cards[i].innerText.toLowerCase();
        cards[i].style.display = text.includes(input) ? "" : "none";
    }
}
</script>