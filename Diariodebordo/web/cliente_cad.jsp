<%-- ARQUIVO: cliente_cad.jsp --%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Cadastro de Cliente</title>
    <link rel="stylesheet" href="css/estilo_geral.css">
</head>
<body class="screen-cliente">
    <div class="form-container">
        <div class="screen-title">CADASTRO DE CLIENTE</div>

        <form action="cliente_proc_cad.jsp" method="post">
            
            <%-- O CAMPO ID FOI REMOVIDO. O MySQL irá gerar o ID automaticamente. --%>

            <div class="form-field-wrapper">
                <div class="form-field">NOME</div>
                <input type="text" name="nome" required placeholder="Digite o Nome Completo do Cliente">
            </div>

            <div class="form-field-wrapper">
                <div class="form-field">CPF</div>
                <input type="text" name="cpf" required placeholder="Ex: 123.456.789-00">
            </div>
            
            <div class="form-field-wrapper">
                <div class="form-field">CONTATO</div>
                <input type="text" name="contato" required placeholder="Ex: (11) 99876-5432">
            </div>

            <div class="button-group">
                <button type="submit" class="btn-primary">AVANÇAR</button>
            </div>
        </form>
    </div>
</body>
</html>