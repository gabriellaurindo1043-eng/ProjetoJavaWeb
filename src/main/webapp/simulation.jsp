<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Simulação de Financiamento</title>
</head>
<body>
<h2>Simulação de Financiamento</h2>
<form action="simulation" method="post">
    Valor do veículo:
    <input type="text" name="valorVeiculo"><br><br>
    Entrada:
    <input type="text" name="entrada"><br><br>
    Taxa de juros (% ao mês):
    <input type="text" name="juros"><br><br>
    Prazo (meses):
    <input type="text" name="prazo"><br><br>
    <input type="submit" value="Calcular">
</form>
</body>
</html>