<%-- 
    Document   : menu_principal
    Tema       : Diário de Bordo - Menu
    Autor      : Tainá de sousa leite RGM: 11241103433
                 Matheus Bastos Alexandre RGM:11241103637
                 Thiago da Silva Monteiro RGM:11241103475
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Diário de Bordo - Menu</title>
    <link rel="stylesheet" href="css/estilo_geral.css">
    <style>
        /* Ajuste específico para garantir que o menu fique centralizado */
        .menu-principal {
            width: 100%;
        }
    </style>
</head>
<body>
    <div class="form-container" style="max-width: 350px;">
        <div class="screen-title">DIÁRIO DE BORDO</div>
        
       <img src="${pageContext.request.contextPath}/imagens/logo2.jpg" 
         alt="Logo da Empresa" 
         style="width: 300px; height: auto; margin-bottom: 40px; border-radius: 2px; position: absolute; top:7; right: 0;  left: 952px;">
 
        
        
        <br>
        
        <div class="menu-principal">
            <a href="registro_cad.jsp" class="menu-box" style="background-color: #8a2be2;">NOVO REGISTRO DIÁRIO</a>
            
            <hr style="border-top: 1px solid #9370db; margin: 20px 0;">
            
            <a href="cliente_cad.jsp" class="menu-box">CLIENTE</a>
            <a href="dados_tecnicos_cad.jsp" class="menu-box">DADOS TÉCNICOS</a>
            <a href="operador_cad.jsp" class="menu-box">OPERADOR</a>
            <a href="departamento_cad.jsp" class="menu-box">DEPARTAMENTO</a>
            <a href="problema_cad.jsp" class="menu-box">PROBLEMA</a>
        </div>
    </div>
</body>
</html>