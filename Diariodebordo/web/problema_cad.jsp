<%-- ARQUIVO: problema_cad.jsp --%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Cadastro de Problema</title>
    <link rel="stylesheet" href="css/estilo_geral.css">
</head>
<body>
    <div class="form-container">
        <div class="screen-title">PROBLEMA</div>

        <form action="problema_proc_cad" method="post">
            
            <div class="form-field-wrapper">
                <div class="form-field">ID_PROBLEMA</div>
                <input type="text" name="id_problema" required placeholder="Digite o ID do Problema (PK)">
            </div>
            
             <div class="form-field-wrapper">
                <div class="form-field">ID REGISTRO PRINCIPAL (FK)</div>
                <input type="text" name="id_registro" required placeholder="Digite o ID gerado na tela principal">
            </div>

            <div class="form-field-wrapper">
                <div class="form-field">DESCRIÇÃO DO PROBLEMA</div>
                <textarea name="descricao" rows="4" required placeholder="Detalhe o que aconteceu..."></textarea>
            </div>

            <div class="form-field-wrapper">
                <div class="form-field">AÇÃO CORRETIVA</div>
                <textarea name="acao_corretiva" rows="4" required placeholder="O que foi feito para corrigir..."></textarea>
            </div>

            <div class="button-group">
                <button type="button" class="btn-secondary">EXCLUIR</button>
                <button type="submit" class="btn-primary">AVANÇAR</button>
            </div>
        </form>
    </div>
</body>
</html>