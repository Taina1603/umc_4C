<%-- ARQUIVO: resultado_cad_departamento.jsp --%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.taina.projeto.model.Departamento"%>
<!DOCTYPE html>
<html>
<head>
    <title>Resultado Departamento</title>
    <link rel="stylesheet" href="css/estilo_geral.css">
</head>
<body>
    <div class="form-container" style="max-width: 500px;">
        <h1 style="color: white; text-align: center;">Resultado do Cadastro de Departamento</h1>
        
        <% Departamento departamento = (Departamento) request.getAttribute("departamento"); %>
        
        <% if (departamento != null) { %>
            <p style="color: #4ac0c0; text-align: center;">Departamento cadastrado com sucesso!</p>
            
            <ul style="list-style: none; padding-left: 0;">
                <li style="background-color: #483d8b; padding: 10px; margin-bottom: 5px; border-radius: 5px;"><strong>ID:</strong> <%= departamento.getIdDepartamento() %></li>
                <li style="background-color: #483d8b; padding: 10px; margin-bottom: 5px; border-radius: 5px;"><strong>Nome:</strong> <%= departamento.getNomeDepartamento() %></li>
            </ul>
        <% } %>

        <br>
        <div style="text-align: center;">
             <a href="menu_principal.jsp" class="btn-primary" style="text-decoration: none; padding: 10px 20px; display: inline-block;">Voltar ao Menu Principal</a>
        </div>
    </div>
</body>
</html>