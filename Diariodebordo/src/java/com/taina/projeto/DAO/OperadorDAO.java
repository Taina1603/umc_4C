// ARQUIVO: com.taina.projeto.dao.OperadorDAO.java
package com.taina.projeto.DAO;

import com.taina.projeto.model.Operador; 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class OperadorDAO {

    /**
     * Tenta cadastrar um novo operador no banco de dados.
     * @param operador O objeto Operador a ser salvo.
     * @return true se o cadastro foi bem-sucedido, false caso contrário.
     */
    public boolean cadastrarOperador(Operador operador) throws ClassNotFoundException {
        // SQL: Os nomes das colunas devem ser iguais aos da sua tabela Operador no MySQL
        String sql = "INSERT INTO Operador (id, nome_operador, setor, maquina_operando) VALUES (?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement stmt = null;
        
        try {
            // 1. Obtém a conexão (Conexao.java)
            conn = Conexao.getConnection(); 
            stmt = conn.prepareStatement(sql);
            
            // 2. Define os valores para o SQL
            stmt.setInt(1, operador.getId());
            stmt.setString(2, operador.getNomeOperador());
            stmt.setString(3, operador.getSetor());
            stmt.setString(4, operador.getMaquinaOperando());
            
            // 3. Executa o comando e verifica se uma linha foi afetada
            return stmt.executeUpdate() > 0; 
            
        } catch (SQLException e) {
            // Imprime o erro no console do NetBeans (muito útil se for erro de PK ou de SQL)
            System.err.println("Erro ao cadastrar operador: " + e.getMessage());
            return false;
        } finally {
            // 4. Fecha os recursos (Statement e Conexão)
            try {
                if (stmt != null) stmt.close();
            } catch (SQLException e) { /* Ignora se fechar falhar */ }
            Conexao.closeConnection(conn); // Usa o método da sua Conexao.java
        }
    }
}