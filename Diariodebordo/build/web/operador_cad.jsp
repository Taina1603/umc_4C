<%-- ARQUIVO: operador_cad.jsp --%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Cadastro de Operador</title>
    <link rel="stylesheet" href="css/estilo_geral.css"> 
</head>
<body class="screen-operator">
    <div class="form-container">
        <div class="screen-title">OPERADOR</div>
        
        <form action="operador_proc_cad" method="post"> 
            
            <div class="form-field-wrapper">
                <div class="form-field">ID</div>
                <input type="text" name="id" required placeholder="Digite o ID do Operador">
            </div>
            
            <div class="form-field-wrapper">
                <div class="form-field">NOME DO OPERADOR</div>
                <input type="text" name="nome_operador" required placeholder="Digite o Nome Completo do Operador">
            </div>
            
            <div class="form-field-wrapper">
                <div class="form-field">SETOR</div>
                <input type="text" name="setor" required placeholder="Ex: Produção, Manutenção">
            </div>
            
            <div class="form-field-wrapper">
                <div class="form-field">MÁQUINA OPERANDO</div>
                <input type="text" name="maquina_operando" required placeholder="Ex: Máquina 05, Robô X200">
            </div>
            
            <div class="button-group">
                <button type="submit" class="btn-primary">AVANÇAR</button>
            </div>
        </form>
    </div>
</body>
</html>