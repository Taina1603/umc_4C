<%-- ARQUIVO: resultado_cad_cliente.jsp --%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.taina.projeto.model.Cliente"%>
<!DOCTYPE html>
<html>
<head>
    <title>Resultado Cliente</title>
    <link rel="stylesheet" href="css/estilo_geral.css">
</head>
<body>
    <div class="form-container" style="max-width: 500px;">
        <h1 style="color: white; text-align: center;">Resultado do Cadastro de Cliente</h1>
        
        <% Cliente cliente = (Cliente) request.getAttribute("cliente"); %>
        
        <% if (cliente != null) { %>
            <p style="color: #4ac0c0; text-align: center;">Cliente cadastrado com sucesso!</p>
            
            <ul style="list-style: none; padding-left: 0;">
                <li style="background-color: #483d8b; padding: 10px; margin-bottom: 5px; border-radius: 5px;"><strong>ID:</strong> <%= cliente.getId() %></li>
                <li style="background-color: #483d8b; padding: 10px; margin-bottom: 5px; border-radius: 5px;"><strong>Nome:</strong> <%= cliente.getNome() %></li>
            </ul>
        <% } %>

        <br>
        <div style="text-align: center;">
             <a href="menu_principal.jsp" class="btn-primary" style="text-decoration: none; padding: 10px 20px; display: inline-block;">Voltar ao Menu Principal</a>
        </div>
    </div>
</body>
</html>