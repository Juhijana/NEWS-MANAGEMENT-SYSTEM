<link rel="stylesheet" href="style.css">
<meta charset="UTF-8">

   

    <div class="login-box">
    <h2>Login</h2>

    <form action="LoginServlet" method="post">
        <input type="text" name="username" placeholder="Enter Username" required>
        <input type="password" name="password" placeholder="Enter Password" required>
        <button type="submit">Login</button>
    </form>
</div>
    <% if(request.getParameter("error")!=null){ %>
        <p style="color:red;">Invalid Credentials</p>
    <% } %>
