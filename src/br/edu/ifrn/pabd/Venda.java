package br.edu.ifrn.pabd;

import java.time.LocalDate;
import java.time.LocalTime;

public class Venda {

    private String identificador;
    private int idCliente;
    private int codigo;
    private int idFuncionario;

    public String getIdentificador() { return identificador; }
    public void setIdentificador(String identificador) { this.identificador = identificador; }

    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }

    public LocalTime getHora() { return hora; }
    public void setHora(LocalTime hora) { this.hora = hora; }

    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }

    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }

    public int getCodigo() { return Funcionario; }
    public void setCodigo(int codigo) { this.codigo = funcionario; }
}