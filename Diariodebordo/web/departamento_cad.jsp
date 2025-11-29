<%-- ARQUIVO: departamento_cad.jsp --%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Cadastro de Departamento</title>
    <link rel="stylesheet" href="css/estilo_geral.css">
</head>
<body class="screen-departamento">
    <div class="form-container">
        <div class="screen-title">DEPARTAMENTO</div>

        <form action="departamento_proc_cad" method="post">
            
            <div class="form-field-wrapper">
                <div class="form-field">ID DEPARTAMENTO</div>
                <input type="text" name="id_departamento" required placeholder="Digite o ID do Departamento">
            </div>

            <div class="form-field-wrapper">
                <div class="form-field">NOME</div>
                <input type="text" name="nome_departamento" required placeholder="Ex: Engenharia, Qualidade">
            </div>

            <div class="form-field-wrapper">
                <div class="form-field">RESPONSÁVEL</div>
                <input type="text" name="responsavel" required placeholder="Nome do responsável pelo setor">
            </div>
            
            <div class="button-group">
                <button type="submit" class="btn-primary">AVANÇAR</button>
            </div>
        </form>
    </div>
</body>
</html>