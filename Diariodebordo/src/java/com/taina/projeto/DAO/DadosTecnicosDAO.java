package com.taina.projeto.DAO;

import com.taina.projeto.model.DadosTecnicos;
// Assumindo que a classe Conexao está no mesmo pacote DAO
import com.taina.projeto.DAO.Conexao; 

import java.sql.Connection;
import java.sql.Date; // Para java.sql.Date
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List; // Importação essencial para o List
import java.util.logging.Level;
import java.util.logging.Logger;

public class DadosTecnicosDAO {
    
    // SQL para Inserção
    private static final String SQL_INSERT = 
        "INSERT INTO dados_tecnicos (id_equipamento, n_robo, status_equipamento, data_registro) VALUES (?, ?, ?, ?)";
        
    // SQL para Consulta
    private static final String SQL_SELECT_ALL = 
        "SELECT id_equipamento, n_robo, status_equipamento, data_registro FROM dados_tecnicos";
    
    // --------------------------------------------------------------------------------------------------
    // 1. MÉTODO DE CADASTRO (PERSISTÊNCIA)
    // --------------------------------------------------------------------------------------------------
    
    public boolean cadastrarDadosTecnicos(DadosTecnicos dados) {
        
        try (
            Connection conn = Conexao.getConnection(); 
            PreparedStatement stmt = conn.prepareStatement(SQL_INSERT);
        ) {
            
            stmt.setInt(1, dados.getIdEquipamento());
            stmt.setString(2, dados.getnRobo());
            stmt.setString(3, dados.getStatus());
            stmt.setDate(4, dados.getDataRegistro()); 
            
            int linhasAfetadas = stmt.executeUpdate();
            
            conn.commit(); 
            
            return linhasAfetadas > 0;

        } catch (SQLException e) {
            Logger.getLogger(DadosTecnicosDAO.class.getName()).log(Level.SEVERE, "Erro SQL ao cadastrar Dados Técnicos.", e);
            e.printStackTrace();
            return false;
            
        } catch (Exception e) {
            Logger.getLogger(DadosTecnicosDAO.class.getName()).log(Level.SEVERE, "Erro inesperado ao cadastrar Dados Técnicos.", e);
            e.printStackTrace();
            return false;
        }
    }
    
    // --------------------------------------------------------------------------------------------------
    // 2. MÉTODO DE BUSCA (LEITURA) - Solução para o erro 'cannot find symbol'
    // --------------------------------------------------------------------------------------------------

    /**
     * Busca todos os registros de Dados Técnicos no banco de dados.
     * @return Uma lista de objetos DadosTecnicos.
     * @throws SQLException Se ocorrer um erro durante a execução da consulta.
     */
    public List<DadosTecnicos> buscarTodos() throws SQLException {
        List<DadosTecnicos> listaDados = new ArrayList<>();
        
        // O try-with-resources fecha automaticamente os recursos
        try (
            Connection conn = Conexao.getConnection();
            PreparedStatement stmt = conn.prepareStatement(SQL_SELECT_ALL);
            ResultSet rs = stmt.executeQuery(); 
        ) {
            while (rs.next()) {
                // Mapeamento dos dados do ResultSet para o objeto Model
                int id = rs.getInt("id_equipamento");
                String robo = rs.getString("n_robo");
                String status = rs.getString("status_equipamento");
                Date data = rs.getDate("data_registro");
                
                // Assumindo que o construtor é DadosTecnicos(id, robo, status, data)
                DadosTecnicos dados = new DadosTecnicos(id, robo, status, data); 
                listaDados.add(dados);
            }
        } catch (SQLException e) {
            Logger.getLogger(DadosTecnicosDAO.class.getName()).log(Level.SEVERE, "Erro ao buscar todos os Dados Técnicos.", e);
            throw e; // Relança a exceção para que o Servlet trate a falha
            
        } catch (Exception e) {
            Logger.getLogger(DadosTecnicosDAO.class.getName()).log(Level.SEVERE, "Erro inesperado na busca.", e);
            return new ArrayList<>(); 
        }
        
        return listaDados;
    }
}