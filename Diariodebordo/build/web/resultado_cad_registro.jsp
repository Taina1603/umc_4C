<%-- 
    Document   : resultado_cad_registro
    Tema       : Resultado do Cadastro Principal
    Autor      : Tainá de Sousa Leite
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.taina.projeto.model.RegistroDiarioBordo"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Resultado do Registro</title>
    <link rel="stylesheet" href="css/estilo_geral.css">
</head>
<body>
    <div class="form-container" style="max-width: 500px;">
        <h1 style="color: white; text-align: center;">Registro do Diário de Bordo Criado!</h1>
        
        <% 
            RegistroDiarioBordo registro = (RegistroDiarioBordo) request.getAttribute("registro"); 
            Integer idGerado = (Integer) request.getAttribute("idRegistroGerado");
        %>
        
        <% if (registro != null && idGerado != null) { %>
            <p style="color: #4ac0c0; font-size: 1.2em; text-align: center; font-weight: bold;">
                Registro principal cadastrado com sucesso!
            </p>
            
            <h2 style="color: white;">Detalhes:</h2>
            <ul style="list-style: none; padding-left: 0;">
                <li style="background-color: #483d8b; padding: 10px; margin-bottom: 5px; border-radius: 5px;">
                    <strong>ID GERADO:</strong> <%= idGerado %> 
                </li>
                <li style="background-color: #483d8b; padding: 10px; margin-bottom: 5px; border-radius: 5px;">
                    <strong>ID Cliente (FK):</strong> <%= registro.getIdCliente() %>
                </li>
                <li style="background-color: #483d8b; padding: 10px; margin-bottom: 5px; border-radius: 5px;">
                    <strong>ID Equipamento (FK):</strong> <%= registro.getIdEquipamento() %>
                </li>
                </ul>
        <% } else { %>
            <p style="color: #ff6347; font-size: 1.2em; text-align: center;">Erro: Ocorreu uma falha grave ao processar o registro.</p>
        <% } %>

        <br>
        <div class="button-group" style="justify-content: center;">
             <a href="menu_principal.jsp" class="btn-primary" style="text-decoration: none; width: 80%;">Voltar ao Menu Principal</a>
        </div>
    </div>
</body>
</html>