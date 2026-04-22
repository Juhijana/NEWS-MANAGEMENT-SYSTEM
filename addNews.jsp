<%@ page contentType="text/html; charset=UTF-8" %>
<%@ include file="navbar.jsp" %>

<div class="container">
<h2>Add News</h2>

<form action="AddNewsServlet" method="post">
    <input type="text" name="title" placeholder="Title" required>
    <textarea name="content" placeholder="Content"></textarea>
    <input type="text" name="author" placeholder="Author">
    <button>Add News</button>
</form>
</div>