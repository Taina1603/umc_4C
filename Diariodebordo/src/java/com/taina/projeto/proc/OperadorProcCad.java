package com.taina.projeto.proc;

import com.taina.projeto.DAO.OperadorDAO;
import com.taina.projeto.model.Operador;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/operador_proc_cad")
public class OperadorProcCad extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Recebe e prepara os parâmetros
        String idParam = request.getParameter("id");
        String nome = request.getParameter("nome_operador");
        String setor = request.getParameter("setor");
        String maquina = request.getParameter("maquina_operando");
        
        // --- INÍCIO DA MELHORIA: Validação de Nulos/Vazios ---
        if (idParam == null || idParam.trim().isEmpty() || 
            nome == null || nome.trim().isEmpty() || 
            setor == null || setor.trim().isEmpty() || 
            maquina == null || maquina.trim().isEmpty()) {
            
            response.sendRedirect("erro.jsp?msg=Todos os campos do operador são obrigatórios.");
            return; // Interrompe a execução
        }
        // --- FIM DA MELHORIA ---

        try {
            // 2. Converte o ID para inteiro e cria o objeto Model
            int id = Integer.parseInt(idParam);
            Operador operador = new Operador(id, nome, setor, maquina);
            
            // 3. Chama o DAO para cadastrar
            OperadorDAO dao = new OperadorDAO();
            boolean sucesso = dao.cadastrarOperador(operador);
            
            // 4. Redireciona para o resultado
            if (sucesso) {
                request.setAttribute("operador", operador);
                request.getRequestDispatcher("resultado_cad_operador.jsp").forward(request, response);
            } else {
                // Se falhar (DAO retornou false)
                response.sendRedirect("erro.jsp?msg=Falha ao cadastrar o operador. Possivelmente o ID já existe ou houve erro na persistência.");
            }
        } catch (NumberFormatException e) {
            // Tratamento de ID inválido
            response.sendRedirect("erro.jsp?msg=O ID do Operador deve ser um número inteiro válido.");
        } catch (Exception e) {
            // --- INÍCIO DA MELHORIA: Tratamento de Exceção Genérica ---
            // Captura qualquer outra exceção não esperada (como erros de DB)
            System.err.println("Erro inesperado ao cadastrar operador: " + e.getMessage());
            e.printStackTrace(); 
            response.sendRedirect("erro.jsp?msg=Ocorreu um erro interno inesperado durante o cadastro.");
            // --- FIM DA MELHORIA ---
        }
    }
}