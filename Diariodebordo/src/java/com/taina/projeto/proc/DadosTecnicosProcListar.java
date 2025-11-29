package com.taina.projeto.proc;

import com.taina.projeto.DAO.DadosTecnicosDAO;
import com.taina.projeto.model.DadosTecnicos;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/dados_tecnicos_listar") // URL que você acessa no navegador
public class DadosTecnicosProcListar extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            // 1. Cria o objeto de acesso ao banco
            DadosTecnicosDAO dao = new DadosTecnicosDAO();
            
            // 2. Chama o método que busca todos os dados
            List<DadosTecnicos> lista = dao.buscarTodos();
            
            // 3. Armazena a lista no objeto 'request' para que a JSP possa usá-la
            request.setAttribute("listaDadosTecnicos", lista);
            
            // 4. Encaminha a requisição e a lista de dados para a JSP
            request.getRequestDispatcher("dados_tecnicos_listar.jsp").forward(request, response);
            
        } catch (SQLException e) {
            // Trata erros de banco de dados
            response.sendRedirect("erro.jsp?msg=Erro ao acessar o banco de dados.");
            e.printStackTrace();
        } catch (Exception e) {
            // Trata erros inesperados (ex: problemas de conexão ou de código)
            response.sendRedirect("erro.jsp?msg=Ocorreu um erro interno inesperado.");
            e.printStackTrace();
        }
    }
}