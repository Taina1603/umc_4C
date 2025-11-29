// ARQUIVO: com.taina.projeto.model.Departamento.java
package com.taina.projeto.model;

public class Departamento {
    private int idDepartamento;
    private String nomeDepartamento;
    private String responsavel;

    public Departamento() {}
    public Departamento(int idDepartamento, String nomeDepartamento, String responsavel) {
        this.idDepartamento = idDepartamento;
        this.nomeDepartamento = nomeDepartamento;
        this.responsavel = responsavel;
    }

    // Getters e Setters
    public int getIdDepartamento() { return idDepartamento; }
    public void setIdDepartamento(int idDepartamento) { this.idDepartamento = idDepartamento; }
    public String getNomeDepartamento() { return nomeDepartamento; }
    public void setNomeDepartamento(String nomeDepartamento) { this.nomeDepartamento = nomeDepartamento; }
    public String getResponsavel() { return responsavel; }
    public void setResponsavel(String responsavel) { this.responsavel = responsavel; }
}