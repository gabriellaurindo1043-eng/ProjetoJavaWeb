package controller;
import java.io.IOException;
import java.text.DecimalFormat;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/simulation")
public class SimulationServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {
        double valorVeiculo =
                Double.parseDouble(request.getParameter("valorVeiculo"));
        double entrada =
                Double.parseDouble(request.getParameter("entrada"));
        double juros =
                Double.parseDouble(request.getParameter("juros")) / 100;
        int prazo =
                Integer.parseInt(request.getParameter("prazo"));
        double valorFinanciado = valorVeiculo - entrada;
        double parcela = (valorFinanciado * juros) /
                (1 - Math.pow(1 + juros, -prazo));
        double totalPago = parcela * prazo;
        double totalJuros = totalPago - valorFinanciado;
        DecimalFormat df = new DecimalFormat("0.00");
        request.setAttribute("parcela", df.format(parcela));
        request.setAttribute("totalPago", df.format(totalPago));
        request.setAttribute("totalJuros", df.format(totalJuros));
        request.getRequestDispatcher("results.jsp")
               .forward(request, response);
    }
}