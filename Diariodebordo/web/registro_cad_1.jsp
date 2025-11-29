<%-- ARQUIVO: registro_cad.jsp --%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Novo Registro Diário de Bordo</title>
    <link rel="stylesheet" href="css/estilo_geral.css">
</head>
<body>
    <div class="form-container">
        <div class="screen-title">REGISTRO PRINCIPAL</div>
        
        <form action="registro_proc_cad" method="post">
            
            <div class="form-field-wrapper">
                <div class="form-field">ID CLIENTE (FK)</div>
                <input type="text" name="id_cliente" required placeholder="ID do Cliente já cadastrado">
            </div>

            <div class="form-field-wrapper">
                <div class="form-field">ID EQUIPAMENTO (FK)</div>
                <input type="text" name="id_equipamento" required placeholder="ID dos Dados Técnicos cadastrados">
            </div>

            <div class="form-field-wrapper">
                <div class="form-field">ID OPERADOR (FK)</div>
                <input type="text" name="id_operador" required placeholder="ID do Operador já cadastrado">
            </div>
            
            <div class="form-field-wrapper">
                <div class="form-field">ID DEPARTAMENTO (FK)</div>
                <input type="text" name="id_departamento" required placeholder="ID do Departamento já cadastrado">
            </div>

            <div class="button-group">
                <button type="button" class="btn-secondary">EXCLUIR</button>
                <button type="submit" class="btn-primary">AVANÇAR</button>
            </div>
        </form>
    </div>
</body>
</html>