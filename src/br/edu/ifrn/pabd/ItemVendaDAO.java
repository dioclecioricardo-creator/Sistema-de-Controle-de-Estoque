package br.edu.ifrn.pabd;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ItemVendaDAO {

    private String url = "jdbc:mysql://localhost:3306/Bellaluna";
    private String user = "prof";
    private String password = "1234";

    public void inserir(ItemVenda itemVenda) throws SQLException {
        // Definir o comando SQL de inserção com parâmetros (?)
        String sql = "INSERT INTO Itens_de_vendas (Codigo, Identificador, Codigo_Produto) VALUES (?, ?, ?)";

        // Abrir conexão com o banco de dados e criar o PreparedStatement usando o SQL
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Substituir os parâmetros pelos dados do item de venda
            stmt.setInt(1, itemVenda.getCodigo());
            stmt.setString(2, itemVenda.getIdentificador());
            stmt.setInt(3, itemVenda.getCodigoProduto());

            // Executar o comando de inserção no banco
            stmt.executeUpdate();

            // Exibir mensagem de confirmação
            System.out.println("Item de venda inserido com sucesso!");
        }
    }

    public List<ItemVenda> listar() throws SQLException {
        // Criar uma lista para armazenar os itens de venda
        List<ItemVenda> lista = new ArrayList<>();

        // Definir o comando SQL para buscar os itens de venda no banco
        String sql = "SELECT Codigo, Identificador, Codigo_Produto FROM Itens_de_vendas";

        // Abrir conexão com o banco de dados e criar o Statement para executar o SQL
        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             // Executar a consulta e armazenar no ResultSet
             ResultSet rs = stmt.executeQuery(sql)) {

            // Percorrer os resultados retornados pelo banco
            while (rs.next()) {
                // Criar um novo objeto ItemVenda
                ItemVenda itemVenda = new ItemVenda();

                // Recuperar os dados do ResultSet e atribuir ao objeto
                itemVenda.setCodigo(rs.getInt("Codigo"));
                itemVenda.setIdentificador(rs.getString("Identificador"));
                itemVenda.setCodigoProduto(rs.getInt("Codigo_Produto"));

                // Adicionar o objeto ItemVenda na lista
                lista.add(itemVenda);
            }
        }
        // Retornar a lista de itens de venda
        return lista;
    }

    public void atualizar(ItemVenda itemVenda) throws SQLException {
        // Definir o comando SQL de atualização com parâmetros (?)
        String sql = "UPDATE Itens_de_vendas SET Identificador = ?, Codigo_Produto = ? WHERE Codigo = ?";

        // Abrir conexão com o banco de dados e criar o PreparedStatement usando o SQL
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Substituir os parâmetros pelos dados do item de venda
            stmt.setString(1, itemVenda.getIdentificador());
            stmt.setInt(2, itemVenda.getCodigoProduto());
            stmt.setInt(3, itemVenda.getCodigo());

            // Executar o comando de atualização no banco
            stmt.executeUpdate();

            // Exibir mensagem de confirmação
            System.out.println("Item de venda atualizado com sucesso!");
        }
    }

    public void deletar(int codigo) throws SQLException {
        // Definir o comando SQL de remoção com parâmetro (?)
        String sql = "DELETE FROM Itens_de_vendas WHERE Codigo = ?";

        // Abrir conexão com o banco de dados e criar o PreparedStatement usando o SQL
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Substituir o parâmetro pelo codigo do item de venda
            stmt.setInt(1, codigo);

            // Executar o comando de exclusão no banco
            stmt.executeUpdate();

            // Exibir mensagem de confirmação
            System.out.println("Item de venda deletado com sucesso!");
        }
    }
}