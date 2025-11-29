package com.taina.projeto.proc;

import com.taina.projeto.DAO.RegistroDiarioBordoDAO;
import com.taina.projeto.model.RegistroDiarioBordo;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/registro_proc_cad")
public class RegistroDiarioBordoProcCad extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Recebe os parâmetros do formulário
        String idClienteParam = request.getParameter("id_cliente");
        String idEquipamentoParam = request.getParameter("id_equipamento");
        String idOperadorParam = request.getParameter("id_operador");
        String idDepartamentoParam = request.getParameter("id_departamento");
        
        // 2. Validação de Campos Obrigatórios (Melhoria)
        if (idClienteParam == null || idClienteParam.trim().isEmpty() ||
            idEquipamentoParam == null || idEquipamentoParam.trim().isEmpty() ||
            idOperadorParam == null || idOperadorParam.trim().isEmpty() ||
            idDepartamentoParam == null || idDepartamentoParam.trim().isEmpty()) {
            
            response.sendRedirect("erro.jsp?msg=Todos os IDs (Cliente, Equipamento, Operador, Departamento) são obrigatórios.");
            return; // Interrompe a execução
        }
        
        try {
            // 3. Converte IDs para inteiro
            int idCliente = Integer.parseInt(idClienteParam);
            int idEquipamento = Integer.parseInt(idEquipamentoParam);
            int idOperador = Integer.parseInt(idOperadorParam);
            int idDepartamento = Integer.parseInt(idDepartamentoParam);
            
            // 4. Cria o objeto Model
            RegistroDiarioBordo registro = new RegistroDiarioBordo(idCliente, idEquipamento, idOperador, idDepartamento);
            
            // 5. Chama o DAO para persistência
            RegistroDiarioBordoDAO dao = new RegistroDiarioBordoDAO();
            // Espera que o DAO retorne o ID gerado (Ex: Chave Primária)
            int idRegistroGerado = dao.cadastrarRegistro(registro);
            
            // 6. Tratamento de Sucesso ou Falha
            if (idRegistroGerado > 0) {
                // Sucesso: Atribui o objeto e o ID gerado para a página de resultado
                request.setAttribute("registro", registro);
                request.setAttribute("idRegistroGerado", idRegistroGerado);
                request.getRequestDispatcher("resultado_cad_registro.jsp").forward(request, response);
            } else {
                // Falha (DAO retornou 0 ou negativo)
                response.sendRedirect("erro.jsp?msg=Falha ao criar o registro. Verifique se os IDs estrangeiros (FKs) existem no banco de dados.");
            }
            
        } catch (NumberFormatException e) {
            // 7. Tratamento de Exceção para IDs Inválidos
            response.sendRedirect("erro.jsp?msg=Todos os campos de ID devem ser preenchidos com números inteiros válidos.");
        } catch (Exception e) {
            // 8. Tratamento de Exceção Genérica (Melhoria para erros de DB ou internos)
            System.err.println("Erro inesperado ao cadastrar registro de bordo: " + e.getMessage());
            e.printStackTrace(); 
            response.sendRedirect("erro.jsp?msg=Ocorreu um erro interno inesperado durante o processamento do registro.");
        }
    }
}