package com.taina.projeto.proc;

import com.taina.projeto.DAO.ClienteDAO;
import com.taina.projeto.model.Cliente;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(urlPatterns = {"/cliente_proc_cad"})
public class ClienteProcCad extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // ** ID REMOVIDO: Não é necessário para um novo cadastro (INSERT). **
        
        // Define a codificação para evitar problemas com caracteres especiais (como acentos)
        request.setCharacterEncoding("UTF-8"); 
        
        String nome = request.getParameter("nome");
        String cpf = request.getParameter("cpf");
        String contato = request.getParameter("contato");
        
        try {
            // 1. Cria o objeto Cliente usando o construtor sem ID (correto para INSERT)
            Cliente cliente = new Cliente(nome, cpf, contato); 
            
            // 2. Chama o DAO
            ClienteDAO dao = new ClienteDAO();
            boolean sucesso = dao.cadastrarCliente(cliente);
            
            if (sucesso) {
                // Se o cadastro foi bem-sucedido:
                request.setAttribute("cliente", cliente);
                
                // Redireciona para a tela de sucesso
                request.getRequestDispatcher("resultado_cad_cliente.jsp").forward(request, response);
            } else {
                // Se o DAO falhou (ex: CPF duplicado, erro de conexão)
                // O erro específico foi logado no System.err em ClienteDAO.java
                response.sendRedirect("erro.jsp?msg=Falha ao cadastrar o cliente. Verifique logs do servidor.");
            }
            
        } catch (Exception e) {
            // Captura qualquer erro inesperado
            e.printStackTrace(); // Imprime o stack trace no log do servidor
            response.sendRedirect("erro.jsp?msg=Erro interno do servidor ao processar cadastro.");
        }
    }
}