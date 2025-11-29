package com.taina.projeto.proc;

import com.taina.projeto.DAO.DepartamentoDAO;
import com.taina.projeto.model.Departamento;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/departamento_proc_cad") // URL que o formulário JSP chamará
public class DepartamentoProcCad extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Recebimento e Limpeza de Parâmetros
        String idParam = request.getParameter("id_departamento");
        String nome = request.getParameter("nome_departamento");
        String responsavel = request.getParameter("responsavel");
        
        // 2. Validação de Campos Obrigatórios
        // Verifica se ID, Nome e Responsável foram preenchidos
        if (idParam == null || idParam.trim().isEmpty() || 
            nome == null || nome.trim().isEmpty() || 
            responsavel == null || responsavel.trim().isEmpty()) {
            
            response.sendRedirect("erro.jsp?msg=Todos os campos (ID, Nome e Responsável) são obrigatórios.");
            return; // Interrompe a execução
        }
        
        try {
            // 3. Conversão de Tipos e Instanciação do Model
            int id = Integer.parseInt(idParam);
            Departamento departamento = new Departamento(id, nome, responsavel);
            
            // 4. Chamada ao DAO para Persistência
            // Assume-se que o DepartamentoDAO não é AutoCloseable neste exemplo.
            DepartamentoDAO dao = new DepartamentoDAO();
            boolean sucesso = dao.cadastrarDepartamento(departamento);
            
            // 5. Tratamento de Sucesso ou Falha
            if (sucesso) {
                // Em caso de sucesso: encaminha (forward) para a página de resultado
                request.setAttribute("departamento", departamento);
                request.getRequestDispatcher("resultado_cad_departamento.jsp").forward(request, response);
            } else {
                // Em caso de falha de persistência (ex: ID já existe)
                response.sendRedirect("erro.jsp?msg=Falha ao cadastrar o departamento. Verifique o ID e tente novamente.");
            }
            
        } catch (NumberFormatException e) {
            // 6. Tratamento de Exceção para ID Inválido
            response.sendRedirect("erro.jsp?msg=ID do departamento deve ser um número válido.");
            
        } catch (Exception e) {
            // 7. Tratamento de Exceção Genérica (ex: SQLException do DAO)
            // Loga o erro no console do servidor para fins de debug
            System.err.println("Erro interno no cadastro de Departamento: " + e.getMessage());
            e.printStackTrace(); 
            
            response.sendRedirect("erro.jsp?msg=Ocorreu um erro interno inesperado durante o cadastro. Consulte o administrador.");
        }
    }
}