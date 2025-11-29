// ARQUIVO: com.taina.projeto.model.Problema.java
package com.taina.projeto.model;

public class Problema {
    private int idProblema;
    private String descricao;
    private String acaoCorretiva;
    private int idRegistro; // FK para RegistroDiarioBordo

    public Problema() {}
    public Problema(int idProblema, String descricao, String acaoCorretiva, int idRegistro) {
        this.idProblema = idProblema;
        this.descricao = descricao;
        this.acaoCorretiva = acaoCorretiva;
        this.idRegistro = idRegistro;
    }

    // Getters e Setters
    public int getIdProblema() { return idProblema; }
    public void setIdProblema(int idProblema) { this.idProblema = idProblema; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public String getAcaoCorretiva() { return acaoCorretiva; }
    public void setAcaoCorretiva(String acaoCorretiva) { this.acaoCorretiva = acaoCorretiva; }
    public int getIdRegistro() { return idRegistro; }
    public void setIdRegistro(int idRegistro) { this.idRegistro = idRegistro; }
}