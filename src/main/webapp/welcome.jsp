<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Bem-vindo</title>
</head>
<body>
<h2>Login realizado com sucesso!</h2>
<p>
    Bem-vindo,
    <%= request.getAttribute("usuario") %>
</p>
</body>
</html>