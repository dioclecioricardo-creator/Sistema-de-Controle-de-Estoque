package br.edu.ifrn.pabd;

public class Produto {
    private int id;
    private String nome;
    private int quantidade;
    private double preco;

    public Produto(int id, String nome, int quantidade, double preco) {
        this.id = id;
        this.nome = nome;
        this.quantidade = quantidade;
        this.preco = preco;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public int getQuantidade() { return quantidade; }
    public double getPreco() { return preco; }

    public void adicionarEstoque(int qtd) { this.quantidade += qtd; }
    public void removerEstoque(int qtd) { this.quantidade -= qtd; }

    @Override
    public String toString() {
        return String.format("ID: %d | Nome: %-20s | Qtd: %-5d | Preço: R$ %.2f", id, nome, quantidade, preco);
    }
}