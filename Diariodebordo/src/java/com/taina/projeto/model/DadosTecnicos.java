// ARQUIVO: com.taina.projeto.model.DadosTecnicos.java




package com.taina.projeto.model;

import java.sql.Date;

public class DadosTecnicos {
    private int idEquipamento;
    private String nRobo;
    private String statusEquipamento;
    private Date dataRegistro;

    public DadosTecnicos() {}
    public DadosTecnicos(int idEquipamento, String nRobo, String statusEquipamento, Date dataRegistro) {
        this.idEquipamento = idEquipamento;
        this.nRobo = nRobo;
        this.statusEquipamento = statusEquipamento;
        this.dataRegistro = dataRegistro;
    }

    // Getters e Setters
    public int getIdEquipamento() { return idEquipamento; }
    public void setIdEquipamento(int idEquipamento) { this.idEquipamento = idEquipamento; }
    public String getnRobo() { return nRobo; }
    public void setnRobo(String nRobo) { this.nRobo = nRobo; }
    public String getStatusEquipamento() { return statusEquipamento; }
    public void setStatusEquipamento(String statusEquipamento) { this.statusEquipamento = statusEquipamento; }
    public Date getDataRegistro() { return dataRegistro; }
    public void setDataRegistro(Date dataRegistro) { this.dataRegistro = dataRegistro; }

    public String getStatus() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}