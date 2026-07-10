package br.edu.ifrn.pabd;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ItemVendaDAO {

    private String url = "jdbc:mysql://localhost:3306/Bellaluna";
    private String user = "root";
    private String password = "123456";

    public void inserir(ItemVenda itemVenda) throws SQLException {
        // SQL ajustado para as colunas reais do banco
        String sql = "INSERT INTO Itens_de_vendas (Identificador_Venda, Codigo_Produto, quantidade) VALUES (?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, itemVenda.getIdentificadorVenda());
            stmt.setInt(2, itemVenda.getCodigoProduto());
            stmt.setInt(3, itemVenda.getQuantidade());

            stmt.executeUpdate();
            System.out.println("Item de venda inserido com sucesso!");
        }
    }

    public List<ItemVenda> listar() throws SQLException {
        List<ItemVenda> lista = new ArrayList<>();
        String sql = "SELECT Identificador_Venda, Codigo_Produto, quantidade FROM Itens_de_vendas";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                ItemVenda itemVenda = new ItemVenda();
                itemVenda.setIdentificadorVenda(rs.getString("Identificador_Venda"));
                itemVenda.setCodigoProduto(rs.getInt("Codigo_Produto"));
                itemVenda.setQuantidade(rs.getInt("quantidade"));
                lista.add(itemVenda);
            }
        }
        return lista;
    }

    public void atualizar(ItemVenda itemVenda) throws SQLException {
        // Como a chave é composta, o WHERE precisa de ambos para identificar o registro único
        String sql = "UPDATE Itens_de_vendas SET quantidade = ? WHERE Identificador_Venda = ? AND Codigo_Produto = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, itemVenda.getQuantidade());
            stmt.setString(2, itemVenda.getIdentificadorVenda());
            stmt.setInt(3, itemVenda.getCodigoProduto());

            stmt.executeUpdate();
            System.out.println("Item de venda atualizado com sucesso!");
        }
    }

    public void deletar(String identificadorVenda, int codigoProduto) throws SQLException {
        // Exclusão baseada na chave primária composta
        String sql = "DELETE FROM Itens_de_vendas WHERE Identificador_Venda = ? AND Codigo_Produto = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, identificadorVenda);
            stmt.setInt(2, codigoProduto);

            stmt.executeUpdate();
            System.out.println("Item de venda deletado com sucesso!");
        }
    }
}