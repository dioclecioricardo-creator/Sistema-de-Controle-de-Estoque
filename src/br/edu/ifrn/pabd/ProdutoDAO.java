package br.edu.ifrn.pabd;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {

    private String url = "jdbc:mysql://localhost:3306/Bellaluna";
    private String user = "prof";
    private String password = "1234";

    public void inserir(Produto produto) throws SQLException {
        // Definir o comando SQL de inserção com parâmetros (?)
        String sql = "INSERT INTO Produtos (Codigo_produto, Descricao, Preco) VALUES (?, ?, ?)";

        // Abrir conexão com o banco de dados e criar o PreparedStatement usando o SQL
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Substituir os parâmetros pelos dados do produto
            stmt.setInt(1, produto.getCodigoProduto());
            stmt.setString(2, produto.getDescricao());
            stmt.setDouble(3, produto.getPreco());

            // Executar o comando de inserção no banco
            stmt.executeUpdate();

            // Exibir mensagem de confirmação
            System.out.println("Produto inserido com sucesso!");
        }
    }

    public List<Produto> listar() throws SQLException {
        // Criar uma lista para armazenar os produtos
        List<Produto> lista = new ArrayList<>();

        // Definir o comando SQL para buscar os produtos no banco
        String sql = "SELECT Codigo_produto, Descricao, Preco FROM Produtos";

        // Abrir conexão com o banco de dados e criar o Statement para executar o SQL
        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             // Executar a consulta e armazenar no ResultSet
             ResultSet rs = stmt.executeQuery(sql)) {

            // Percorrer os resultados retornados pelo banco
            while (rs.next()) {
                // Criar um novo objeto Produto
                Produto produto = new Produto();

                // Recuperar os dados do ResultSet e atribuir ao objeto
                produto.setCodigoProduto(rs.getInt("Codigo_produto"));
                produto.setDescricao(rs.getString("Descricao"));
                produto.setPreco(rs.getDouble("Preco"));

                // Adicionar o objeto Produto na lista
                lista.add(produto);
            }
        }
        // Retornar a lista de produtos
        return lista;
    }

    public void atualizar(Produto produto) throws SQLException {
        // Definir o comando SQL de atualização com parâmetros (?)
        String sql = "UPDATE Produtos SET Descricao = ?, Preco = ? WHERE Codigo_produto = ?";

        // Abrir conexão com o banco de dados e criar o PreparedStatement usando o SQL
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Substituir os parâmetros pelos dados do produto
            stmt.setString(1, produto.getDescricao());
            stmt.setDouble(2, produto.getPreco());
            stmt.setInt(3, produto.getCodigoProduto());

            // Executar o comando de atualização no banco
            stmt.executeUpdate();

            // Exibir mensagem de confirmação
            System.out.println("Produto atualizado com sucesso!");
        }
    }

    public void deletar(int codigo) throws SQLException {
        // Definir o comando SQL de remoção com parâmetro (?)
        String sql = "DELETE FROM Produtos WHERE Codigo_produto = ?";

        // Abrir conexão com o banco de dados e criar o PreparedStatement usando o SQL
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Substituir o parâmetro pelo codigo do produto
            stmt.setInt(1, codigo);

            // Executar o comando de exclusão no banco
            stmt.executeUpdate();

            // Exibir mensagem de confirmação
            System.out.println("Produto deletado com sucesso!");
        }
    }
}