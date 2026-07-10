package br.edu.ifrn.pabd;

public class ProdutoDAO {
    private int codigoProduto;
    private String descricao;
    private double preco;

    // Construtor padrão que o seu DAO usa na linha 37 (new Produto())
    public ProdutoDAO() {
    }

    // Construtor completo para facilitar a criação no Main
    public ProdutoDAO(int codigoProduto, String descricao, double preco) {
        this.codigoProduto = codigoProduto;
        this.descricao = descricao;
        this.preco = preco;
    }

    // Getters e Setters com os nomes exatos exigidos pelo ProdutoDAO
    public int getCodigoProduto() { return codigoProduto; }
    public void setCodigoProduto(int codigoProduto) { this.codigoProduto = codigoProduto; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    @Override
    public String toString() {
        return String.format("Código: %d | Descrição: %-20s | Preço: R$ %.2f", codigoProduto, descricao, preco);
    }
}