// ARQUIVO: com.taina.projeto.model.RegistroDiarioBordo.java
package com.taina.projeto.model;

import java.sql.Timestamp;

public class RegistroDiarioBordo {
    private int idRegistro;
    private int idCliente;
    private int idEquipamento;
    private int idOperador;
    private int idDepartamento;
    private Timestamp dataHoraRegistro; 

    public RegistroDiarioBordo() {}

    // Construtor sem o ID do Registro (que é auto-gerado)
    public RegistroDiarioBordo(int idCliente, int idEquipamento, int idOperador, int idDepartamento) {
        this.idCliente = idCliente;
        this.idEquipamento = idEquipamento;
        this.idOperador = idOperador;
        this.idDepartamento = idDepartamento;
    }

    // Getters e Setters (O ID do registro é o mais importante)
    public int getIdRegistro() { return idRegistro; }
    public void setIdRegistro(int idRegistro) { this.idRegistro = idRegistro; }
    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }
    public int getIdEquipamento() { return idEquipamento; }
    public void setIdEquipamento(int idEquipamento) { this.idEquipamento = idEquipamento; }
    public int getIdOperador() { return idOperador; }
    public void setIdOperador(int idOperador) { this.idOperador = idOperador; }
    public int getIdDepartamento() { return idDepartamento; }
    public void setIdDepartamento(int idDepartamento) { this.idDepartamento = idDepartamento; }
    public Timestamp getDataHoraRegistro() { return dataHoraRegistro; }
    public void setDataHoraRegistro(Timestamp dataHoraRegistro) { this.dataHoraRegistro = dataHoraRegistro; }
}