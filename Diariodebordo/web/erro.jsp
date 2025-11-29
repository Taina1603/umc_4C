<%-- 
    Document   : erro
    Tema       : Tela de Erro Genérica
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Ocorreu um Erro</title>
    <link rel="stylesheet" href="css/estilo_geral.css">
</head>
<body>
    <div class="form-container" style="max-width: 400px; background-color: #7b241c;">
        <h1 style="color: white; text-align: center;">🚨 ERRO DE PROCESSAMENTO</h1>
        
        <p style="color: #ffcccb; font-size: 1.1em; text-align: center;">
            Uma falha ocorreu durante a execução da operação.
        </p>
        
        <p style="color: white; font-weight: bold; padding: 15px; border: 1px dashed white;">
            Detalhes: <%= request.getParameter("msg") != null ? request.getParameter("msg") : "Detalhe não especificado." %>
        </p>

        <br>
        <div class="button-group" style="justify-content: center;">
             <a href="menu_principal.jsp" class="btn-primary" style="text-decoration: none; background-color: #4ac0c0; width: 80%;">Voltar ao Menu Principal</a>
        </div>
    </div>
</body>
</html>