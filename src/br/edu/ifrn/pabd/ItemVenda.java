package br.edu.ifrn.pabd;

public class ItemVenda {

    private String identificadorVenda;
    private int codigoProduto;
    private int quantidade; 

    public String getIdentificadorVenda() { return identificadorVenda; }
    public void setIdentificadorVenda(String identificadorVenda) { this.identificadorVenda = identificadorVenda; }

    public int getCodigoProduto() { return codigoProduto; }
    public void setCodigoProduto(int codigoProduto) { this.codigoProduto = codigoProduto; }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
}