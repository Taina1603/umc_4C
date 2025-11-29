<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Lista de Dados Técnicos</title>
        <style>
            table, th, td { border: 1px solid #ccc; border-collapse: collapse; padding: 8px; }
            th { background-color: #f2f2f2; }
        </style>
    </head>
    <body>
        <h1>📋 Registros de Dados Técnicos</h1>
        
        <%-- Verifica se a lista existe e não está vazia --%>
        <c:choose>
            <c:when test="${empty listaDadosTecnicos}">
                <p>Nenhum dado técnico foi encontrado.</p>
            </c:when>
            <c:otherwise>
                <table>
                    <thead>
                        <tr>
                            <th>ID Equipamento</th>
                            <th>Nº Robô</th>
                            <th>Status</th>
                            <th>Data Registro</th>
                        </tr>
                    </thead>
                    <tbody>
                        <%-- Loop JSTL: Itera sobre a lista que o Servlet armazenou no 'request' --%>
                        <c:forEach var="dado" items="${listaDadosTecnicos}">
                            <tr>
                                <td><c:out value="${dado.idEquipamento}"/></td>
                                <td><c:out value="${dado.nRobo}"/></td>
                                <td><c:out value="${dado.status}"/></td>
                                <td><c:out value="${dado.dataRegistro}"/></td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:otherwise>
        </c:choose>
        
        <p><a href="index.html">Voltar ao Menu Principal</a></p>
    </body>
</html>