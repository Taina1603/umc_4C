<%-- ARQUIVO: resultado_cad_problema.jsp --%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.taina.projeto.model.Problema"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Resultado Problema</title>
    <link rel="stylesheet" href="css/estilo_geral.css">
</head>
<body>
    <div class="form-container" style="max-width: 500px;">
        <h1 style="color: white; text-align: center;">Resultado do Problema Registrado</h1>
        
        <% Problema problema = (Problema) request.getAttribute("problema"); %>
        
        <% if (problema != null) { %>
            <p style="color: #4ac0c0; font-size: 1.2em; text-align: center;">Problema e Ação Corretiva registrados com sucesso!</p>
            
            <h2 style="color: white;">Detalhes:</h2>
            <ul style="list-style: none; padding-left: 0;">
                <li style="background-color: #483d8b; padding: 10px; margin-bottom: 5px; border-radius: 5px;"><strong>ID Problema:</strong> <%= problema.getIdProblema() %></li>
                <li style="background-color: #483d8b; padding: 10px; margin-bottom: 5px; border-radius: 5px;"><strong>Registro (FK):</strong> <%= problema.getIdRegistro() %></li>
            </ul>
        <% } %>

        <br>
        <div style="text-align: center;">
             <a href="menu_principal.jsp" class="btn-primary" style="text-decoration: none; padding: 10px 20px; display: inline-block;">Voltar ao Menu Principal</a>
        </div>
    </div>
</body>
</html>