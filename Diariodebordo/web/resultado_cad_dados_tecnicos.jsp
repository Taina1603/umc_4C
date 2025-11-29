<%-- ARQUIVO: resultado_cad_dados_tecnicos.jsp --%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.taina.projeto.model.DadosTecnicos"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Resultado Dados Técnicos</title>
    <link rel="stylesheet" href="css/estilo_geral.css">
</head>
<body>
    <div class="form-container" style="max-width: 500px;">
        <h1 style="color: white; text-align: center;">Resultado Dados Técnicos</h1>
        
        <% DadosTecnicos dados = (DadosTecnicos) request.getAttribute("dados"); %>
        
        <% if (dados != null) { %>
            <p style="color: #4ac0c0; font-size: 1.2em; text-align: center;">Dados Técnicos cadastrados com sucesso!</p>
            
            <h2 style="color: white;">Detalhes:</h2>
            <ul style="list-style: none; padding-left: 0;">
                <li style="background-color: #483d8b; padding: 10px; margin-bottom: 5px; border-radius: 5px;"><strong>ID:</strong> <%= dados.getIdEquipamento() %></li>
                <li style="background-color: #483d8b; padding: 10px; margin-bottom: 5px; border-radius: 5px;"><strong>Nº Robô:</strong> <%= dados.getnRobo() %></li>
            </ul>
        <% } %>

        <br>
        <div style="text-align: center;">
             <a href="menu_principal.jsp" class="btn-primary" style="text-decoration: none; padding: 10px 20px; display: inline-block;">Voltar ao Menu Principal</a>
        </div>
    </div>
</body>
</html>