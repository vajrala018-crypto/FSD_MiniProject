<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="header.jspf" %>
<div class="card login-box">
  <h2>New User Registration</h2>
  <% if (request.getAttribute("error") != null) { %>
    <div class="error"><%= Html.esc(request.getAttribute("error")) %></div>
  <% } %>
  <form method="post" action="<%= cp %>/register">
    <label>Full Name</label><input type="text" name="name" required>
    <label>Roll No (optional)</label><input type="text" name="rollNo">
    <label>Email</label><input type="email" name="email" required>
    <label>Password</label><input type="password" name="password" required>
    <br><br><button type="submit">Register</button>
  </form>
  <p style="margin-top:14px;font-size:14px;">Already have an account? <a href="<%= cp %>/login">Login</a></p>
</div>
<%@ include file="footer.jspf" %>
