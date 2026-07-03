package br.edu.ifrn.pabd;

import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {

        // Instancia o DAO de Produtos
        ProdutoDAO dao = new ProdutoDAO();

        // 1. INSERIR um novo produto
        Produto novo = new Produto();
        novo.setCodigoProduto(101);
        novo.setDescricao("Pizza Grande Calabresa");
        novo.setPreco(45.90);
        dao.inserir(novo);
        System.out.println("Produto inserido com sucesso!");

        // 2. LISTAR todos os produtos
        List<Produto> produtos = dao.listar();
        System.out.println("\nLista de produtos no banco:");
        for (Produto p : produtos) {
            System.out.println(p.getCodigoProduto() + " - " + p.getDescricao() + " - R$ " + p.getPreco());
        }

        // 3. ATUALIZAR um produto existente
        Produto atualizar = new Produto();
        atualizar.setCodigoProduto(101); // Mesmo código para atualizar o que criamos
        atualizar.setDescricao("Pizza Grande Calabresa c/ Borda");
        atualizar.setPreco(52.00);
        dao.atualizar(atualizar);
        System.out.println("\nProduto atualizado com sucesso!");

        // 4. DELETAR um produto pelo código (Ex: deletando o produto de código 102)
        dao.deletar(102);
        System.out.println("\nTentativa de deleção concluída.");
    }
}