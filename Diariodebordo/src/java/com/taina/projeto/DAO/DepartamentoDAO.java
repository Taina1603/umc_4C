// ARQUIVO: com.taina.projeto.dao.DepartamentoDAO.java
package com.taina.projeto.DAO;

import com.taina.projeto.model.Departamento;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DepartamentoDAO {

    public boolean cadastrarDepartamento(Departamento departamento) throws ClassNotFoundException {
        // SQL: Os nomes das colunas devem ser iguais aos da sua tabela Departamento no MySQL
        String sql = "INSERT INTO Departamento (id_departamento, nome_departamento, responsavel) VALUES (?, ?, ?)";
        Connection conn = null;
        PreparedStatement stmt = null;
        
        try {
            conn = Conexao.getConnection(); // Utiliza o seu arquivo Conexao.java
            stmt = conn.prepareStatement(sql);
            
            stmt.setInt(1, departamento.getIdDepartamento());
            stmt.setString(2, departamento.getNomeDepartamento());
            stmt.setString(3, departamento.getResponsavel());
            
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar departamento: " + e.getMessage());
            return false;
        } finally {
            try {
                if (stmt != null) stmt.close();
            } catch (SQLException e) {}
            Conexao.closeConnection(conn);
        }
    }
}