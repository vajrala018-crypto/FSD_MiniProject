<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="header.jspf" %>
<div class="card login-box">
  <h2>Login</h2>
  <% if (request.getAttribute("error") != null) { %>
    <div class="error"><%= Html.esc(request.getAttribute("error")) %></div>
  <% } %>
  <% if (request.getParameter("msg") != null) { %>
    <div class="msg"><%= Html.esc(request.getParameter("msg")) %></div>
  <% } %>
  <form method="post" action="<%= cp %>/login">
    <label>Email</label><input type="email" name="email" required>
    <label>Password</label><input type="password" name="password" required>
    <br><br><button type="submit">Login</button>
  </form>
  <p style="margin-top:14px;font-size:14px;">New user? <a href="<%= cp %>/register">Register here</a></p>
</div>
<%@ include file="footer.jspf" %>
