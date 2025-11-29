package com.taina.projeto.DAO;

import com.taina.projeto.model.Cliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ClienteDAO {

    // Método para CADASTRAR (INSERT) um novo cliente
    public boolean cadastrarCliente(Cliente cliente) throws ClassNotFoundException {
        
        Connection conn = null;
        PreparedStatement pstmt = null; // Declarado fora do try para o finally
        
        try {
            conn = Conexao.getConnection();
            
            if (conn == null) {
                // Se a conexão falhar, retorna imediatamente
                System.err.println("ERRO: Falha ao obter conexão com o banco de dados.");
                return false;
            }
            
            // SQL de INSERT: Não inclui o 'id' pois deve ser AUTO_INCREMENT
            String sql = "INSERT INTO cliente (nome, cpf, contato) VALUES (?, ?, ?)";
            pstmt = conn.prepareStatement(sql);
            
            // CORREÇÃO CRÍTICA: Mapeamento de índices agora correto (1, 2, 3)
            pstmt.setString(1, cliente.getNome()); 
            pstmt.setString(2, cliente.getCpf());  
            pstmt.setString(3, cliente.getContato()); 
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                conn.commit(); // Confirma a transação
                return true;
            } else {
                return false;
            }
            
        } catch (SQLException e) {
            // DETECTOR DE ERROS: Imprime a razão da falha no INSERT
            System.err.println("ERRO DE INSERÇÃO NO BANCO DE DADOS!");
            System.err.println("SQLState: " + e.getSQLState());
            System.err.println("Detalhes do MySQL: " + e.getMessage());
            
            try {
                if (conn != null) {
                    conn.rollback(); // Desfaz a transação em caso de erro
                }
            } catch (SQLException ex) {
                System.err.println("Erro ao tentar rollback: " + ex.getMessage());
            }
            return false;
            
        } finally {
            // Garante que os recursos sejam fechados
            try {
                if (pstmt != null) pstmt.close(); // Fecha o PreparedStatement
            } catch (SQLException e) {}
            Conexao.closeConnection(conn); // Fecha a conexão
        }
    }
    
    // Método para ATUALIZAR (UPDATE) um cliente existente
    public boolean atualizarCliente(Cliente cliente) throws ClassNotFoundException {
        
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = Conexao.getConnection();
            
            if (conn == null) {
                return false;
            }
            
            // SQL de UPDATE: Define novos valores ONDE o ID corresponde
            String sql = "UPDATE cliente SET nome = ?, cpf = ?, contato = ? WHERE id = ?";
            pstmt = conn.prepareStatement(sql);
            
            // Mapeamento:
            pstmt.setString(1, cliente.getNome());
            pstmt.setString(2, cliente.getCpf());
            pstmt.setString(3, cliente.getContato());
            pstmt.setInt(4, cliente.getId()); // O ID é usado para localizar o registro
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                conn.commit();
                return true;
            } else {
                return false;
            }
            
        } catch (SQLException e) {
            System.err.println("ERRO DE ATUALIZAÇÃO NO BANCO DE DADOS!");
            e.printStackTrace();
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (SQLException ex) {
                System.err.println("Erro ao tentar rollback: " + ex.getMessage());
            }
            return false;
            
        } finally {
            try {
                if (pstmt != null) pstmt.close();
            } catch (SQLException e) {}
            Conexao.closeConnection(conn);
        }
    }
}