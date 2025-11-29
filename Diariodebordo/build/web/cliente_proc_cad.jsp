<%-- ARQUIVO CORRIGIDO: cliente_proc_cad.jsp --%>
<%@page import="com.taina.projeto.DAO.ClienteDAO"%>
<%@page import="com.taina.projeto.model.Cliente"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    // Este código recebe os dados e chama o DAO
    try {
        // Recebe APENAS os dados de cadastro. O ID é gerado pelo MySQL.
        // As linhas de tratamento do ID foram REMOVIDAS.
        String nome = request.getParameter("nome");
        String cpf = request.getParameter("cpf");
        String contato = request.getParameter("contato");

        // Cria o objeto Model
        Cliente cliente = new Cliente();
        // REMOVIDO: cliente.setId(id);
        cliente.setNome(nome);
        cliente.setCpf(cpf);
        cliente.setContato(contato);

        // Chama o DAO para cadastrar
        ClienteDAO dao = new ClienteDAO();
        boolean sucesso = dao.cadastrarCliente(cliente);

        // Feedback
        if (sucesso) {
            response.sendRedirect("cadastro_sucesso.jsp");
        } else {
            // Se falhou (erro no DAO - conexão, CPF duplicado, etc.)
            // O detalhe do erro estará impresso no System.err do servidor (Classe ClienteDAO)
            response.sendRedirect("cadastro_erro.jsp?msg=Falha ao salvar no banco de dados.");
        }
        
    } catch (Exception e) {
        // Captura qualquer erro de processamento que não seja do DAO
        System.err.println("Erro ao processar dados no JSP: " + e.getMessage());
        response.sendRedirect("cadastro_erro.jsp?msg=Erro interno ao processar cadastro. Verifique os logs.");
    }
%>