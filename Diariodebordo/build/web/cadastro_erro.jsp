<%-- ARQUIVO: cadastro_erro.jsp --%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Erro no Cadastro</title>
</head>
<body>
    <h1>❌ ERRO AO REALIZAR O CADASTRO!</h1>
    <p>Ocorreu uma falha durante a tentativa de salvar os dados no banco.</p>
    <p>Detalhes (se disponíveis): <%= request.getParameter("msg") != null ? request.getParameter("msg") : "Verifique a janela 'Output' do NetBeans para a mensagem de erro do MySQL." %></p>
    <br>
    <a href="cliente_cad.jsp">Tentar novamente</a>
</body>
</html>