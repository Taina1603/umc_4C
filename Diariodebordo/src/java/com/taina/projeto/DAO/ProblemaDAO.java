// ARQUIVO: com.taina.projeto.dao.ProblemaDAO.java
package com.taina.projeto.DAO;

import com.taina.projeto.model.Problema;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ProblemaDAO {

    public boolean cadastrarProblema(Problema problema) throws ClassNotFoundException {
        String sql = "INSERT INTO Problema (id_problema, descricao, acao_corretiva, id_registro) VALUES (?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement stmt = null;
        
        try {
            conn = Conexao.getConnection();
            stmt = conn.prepareStatement(sql);
            
            stmt.setInt(1, problema.getIdProblema());
            stmt.setString(2, problema.getDescricao());
            stmt.setString(3, problema.getAcaoCorretiva());
            stmt.setInt(4, problema.getIdRegistro()); // FK para o registro principal
            
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar Problema: " + e.getMessage());
            return false;
        } finally {
            try {
                if (stmt != null) stmt.close();
            } catch (SQLException e) {}
            Conexao.closeConnection(conn);
        }
    }
}