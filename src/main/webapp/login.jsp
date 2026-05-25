<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
</head>
<body>
<h2>Login do Sistema</h2>
<%
    String erro = request.getParameter("erro");

    if(erro != null){
%>
<p style="color:red;">
    Usuário ou senha inválidos!
</p>
<%
    }
%>
<form action="login" method="post">
    Usuário:
    <input type="text" name="usuario"><br><br>
    Senha:
    <input type="password" name="senha"><br><br>
    <input type="submit" value="Entrar">
</form>
</body>
</html>