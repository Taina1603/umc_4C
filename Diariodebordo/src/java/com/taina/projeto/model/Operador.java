package com.taina.projeto.model;
// Classe que define os dados da tabela Operador
public class Operador {
    private int id;
    private String nomeOperador;
    private String setor;
    private String maquinaOperando;
    public Operador() {}
    public Operador(int id, String nomeOperador, String setor, String maquinaOperando) {
        this.id = id;
        this.nomeOperador = nomeOperador;
        this.setor = setor;
        this.maquinaOperando = maquinaOperando;
    }
    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNomeOperador() { return nomeOperador; }
    public void setNomeOperador(String nomeOperador) { this.nomeOperador = nomeOperador; }
    public String getSetor() { return setor; }
    public void setSetor(String setor) { this.setor = setor; }
    public String getMaquinaOperando() { return maquinaOperando; }
    public void setMaquinaOperando(String maquinaOperando) { this.maquinaOperando = maquinaOperando; }
}