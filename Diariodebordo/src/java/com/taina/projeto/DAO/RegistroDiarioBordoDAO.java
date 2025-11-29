// ARQUIVO: com.taina.projeto.dao.RegistroDiarioBordoDAO.java
package com.taina.projeto.DAO;

import com.taina.projeto.model.RegistroDiarioBordo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class RegistroDiarioBordoDAO {

    public int cadastrarRegistro(RegistroDiarioBordo registro) throws ClassNotFoundException {
        String sql = "INSERT INTO Registro_Diario_Bordo (id_cliente, id_equipamento, id_operador, id_departamento) VALUES (?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        int idGerado = -1;
        
        try {
            conn = Conexao.getConnection();
            // Solicita o retorno da chave gerada (ID)
            stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            
            // Define as FKs
            stmt.setInt(1, registro.getIdCliente());
            stmt.setInt(2, registro.getIdEquipamento());
            stmt.setInt(3, registro.getIdOperador());
            stmt.setInt(4, registro.getIdDepartamento());
            
            int linhasAfetadas = stmt.executeUpdate();
            
            if (linhasAfetadas > 0) {
                // Pega o ID (PK) gerado pelo banco
                rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    idGerado = rs.getInt(1);
                    registro.setIdRegistro(idGerado); 
                }
            }
            return idGerado;
            
        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar Registro Diário de Bordo: " + e.getMessage());
            return -1;
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
            } catch (SQLException e) {}
            Conexao.closeConnection(conn);
        }
    }
}