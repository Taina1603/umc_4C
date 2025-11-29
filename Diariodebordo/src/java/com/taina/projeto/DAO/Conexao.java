package com.taina.projeto.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    
    // Configurações do XAMPP
    private static final String URL = "jdbc:mysql://localhost:3306/diariodebordo?useTimezone=true&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";
    // CORREÇÃO AQUI: Usando o driver moderno
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver"; 

    /**
     * Tenta obter uma nova conexão com o banco de dados.
     * @return Objeto Connection.
     * @throws SQLException Se houver falha na conexão.
     */
    public static Connection getConnection() throws SQLException {
        try {
            // 1. Carrega o Driver (Necessário apenas para compatibilidade legada, mas boa prática)
            Class.forName(DRIVER); 
            
            // 2. Obtém a Conexão
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            
            // Opcional, mas recomendado: Desliga o Auto-Commit para gerenciar transações no DAO/Service
            conn.setAutoCommit(false); 
            
            return conn;
            
        } catch (ClassNotFoundException e) {
            // Loga o erro se o JAR do MySQL Connector não estiver no projeto
            System.err.println("ERRO FATAL: Driver MySQL não encontrado. Adicione o .jar ao projeto.");
            System.err.println("Detalhes: " + e.getMessage());
            // Lança uma exceção de tempo de execução, pois este é um erro irrecuperável de configuração.
            throw new RuntimeException("Falha ao carregar o driver JDBC.", e); 
        }
        // Se a conexão falhar (SQLException), a exceção é lançada para o método chamador (DAO)
    }
    
    /**
     * Fecha a conexão com segurança.
     * @param conn A conexão a ser fechada.
     */
    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                System.err.println("Erro ao fechar conexão: " + e.getMessage());
            }
        }
    }
}