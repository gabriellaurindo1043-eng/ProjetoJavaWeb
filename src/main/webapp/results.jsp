<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Resultado</title>
</head>
<body>
<h2>Resultado da Simulação</h2>
<p>
    Valor da parcela:
    R$ <%= request.getAttribute("parcela") %>
</p>
<p>
    Valor total pago:
    R$ <%= request.getAttribute("totalPago") %>
</p>
<p>
    Total de juros pagos:
    R$ <%= request.getAttribute("totalJuros") %>
</p>
</body>
</html>