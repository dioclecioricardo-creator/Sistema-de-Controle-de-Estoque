package br.edu.ifrn.pabd;

import java.time.LocalDate;
import java.time.LocalTime;

public class Venda {

    private String identificador;
    private LocalDate data; 
    private LocalTime hora; 
    private int idCliente;
    private int idFuncionario;

    public String getIdentificador() { return identificador; }
    public void setIdentificador(String identificador) { this.identificador = identificador; }

    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }

    public LocalTime getHora() { return hora; }
    public void setHora(LocalTime hora) { this.hora = hora; }

    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }

    public int getIdFuncionario() { return idFuncionario; } 
    public void setIdFuncionario(int idFuncionario) { this.idFuncionario = idFuncionario; }
}