package com.taina.projeto.proc;

import com.taina.projeto.DAO.ProblemaDAO;
import com.taina.projeto.model.Problema;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/problema_proc_cad")
public class ProblemaProcCad extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Recebe os parâmetros do formulário
        String idProblemaParam = request.getParameter("id_problema");
        String descricao = request.getParameter("descricao");
        String acaoCorretiva = request.getParameter("acao_corretiva");
        String idRegistroParam = request.getParameter("id_registro");
        
        // 2. Validação de Campos Obrigatórios (Melhoria)
        if (idProblemaParam == null || idProblemaParam.trim().isEmpty() ||
            descricao == null || descricao.trim().isEmpty() ||
            acaoCorretiva == null || acaoCorretiva.trim().isEmpty() ||
            idRegistroParam == null || idRegistroParam.trim().isEmpty()) {
            
            response.sendRedirect("erro.jsp?msg=Todos os campos são obrigatórios para o cadastro de Problema.");
            return; // Interrompe a execução
        }
        
        try {
            // 3. Converte IDs para inteiro
            int idProblema = Integer.parseInt(idProblemaParam);
            int idRegistro = Integer.parseInt(idRegistroParam);
            
            // 4. Cria o objeto Model
            Problema problema = new Problema(idProblema, descricao, acaoCorretiva, idRegistro);
            
            // 5. Chama o DAO para persistência
            ProblemaDAO dao = new ProblemaDAO();
            boolean sucesso = dao.cadastrarProblema(problema);
            
            // 6. Tratamento de Sucesso ou Falha
            if (sucesso) {
                request.setAttribute("problema", problema);
                request.getRequestDispatcher("resultado_cad_problema.jsp").forward(request, response);
            } else {
                response.sendRedirect("erro.jsp?msg=Falha ao cadastrar Problema. Verifique se o ID do Problema já existe ou se o ID de Registro está correto.");
            }
            
        } catch (NumberFormatException e) {
            // 7. Tratamento de Exceção para IDs Inválidos
            response.sendRedirect("erro.jsp?msg=Os IDs devem ser números inteiros válidos.");
        } catch (Exception e) {
            // 8. Tratamento de Exceção Genérica (Melhoria para capturar erros de DB, etc.)
            System.err.println("Erro inesperado ao cadastrar problema: " + e.getMessage());
            e.printStackTrace(); 
            response.sendRedirect("erro.jsp?msg=Ocorreu um erro interno inesperado. Tente novamente.");
        }
    }
}