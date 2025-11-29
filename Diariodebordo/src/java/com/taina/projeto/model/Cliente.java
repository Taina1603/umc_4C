package com.taina.projeto.model;

public class Cliente {
    
    private int id;
    private String nome;
    private String cpf;
    private String contato;
    
    // 1. Construtor Vazio (Default) - Necessário para Frameworks
    public Cliente() {}
    
    // 2. Construtor Completo - Usado principalmente para UPDATE ou consultas (SELECT)
    public Cliente(int id, String nome, String cpf, String contato) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.contato = contato;
    }
    
    // 3. Construtor para CADASTRO (INSERT) - Otimizado para ignorar o ID (Auto-Incremento)
    public Cliente(String nome, String cpf, String contato) {
        // Não é necessário definir 'this.id' aqui, pois o BD irá gerá-lo.
        this.nome = nome;
        this.cpf = cpf;
        this.contato = contato;
    }
    
    // Métodos Getters e Setters (Acessores e Modificadores)
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    
    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }
    
    public String getContato() { return contato; }
    public void setContato(String contato) { this.contato = contato; }
}