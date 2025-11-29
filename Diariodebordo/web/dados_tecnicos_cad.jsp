<%-- ARQUIVO: dados_tecnicos_cad.jsp --%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Cadastro Dados Técnicos</title>
    <link rel="stylesheet" href="css/estilo_geral.css">
</head>
<body>
    <div class="form-container">
        <div class="screen-title">DADOS TÉCNICOS</div>

        <form action="dados_tecnicos_proc_cad" method="post">
            
            <div class="form-field-wrapper">
                <div class="form-field">ID_EQUIPAMENTO</div>
                <input type="text" name="id_equipamento" required placeholder="Digite o ID do Equipamento">
            </div>

            <div class="form-field-wrapper">
                <div class="form-field">Nº DO ROBÔ</div>
                <input type="text" name="n_robo" required placeholder="Ex: R2000">
            </div>

            <div class="form-field-wrapper">
                <div class="form-field">STATUS DO EQUIPAMENTO</div>
                <input type="text" name="status_equipamento" required placeholder="Ex: Operacional, Manutenção, Quebrado">
            </div>
            
            <div class="form-field-wrapper">
                <div class="form-field">DATA DE REGISTRO</div>
                <input type="date" name="data_registro" required>
            </div>

            <div class="button-group">
                <button type="button" class="btn-secondary">EXCLUIR</button>
                <button type="submit" class="btn-primary">AVANÇAR</button>
            </div>
        </form>
    </div>
</body>
</html>