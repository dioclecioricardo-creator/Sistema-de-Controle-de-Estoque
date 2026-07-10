package br.edu.ifrn.pabd;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    private String url = "jdbc:mysql://localhost:3306/Bellaluna";
    private String user = "root";
    private String password = "123456";

    public void inserir(Cliente cliente) throws SQLException {
        // Definir o comando SQL de inserção com parâmetros (?)
        String sql = "INSERT INTO Clientes (ID_CLIENTE, Nome, Telefone) VALUES (?, ?, ?)";

        // Abrir conexão com o banco de dados e criar o PreparedStatement usando o SQL
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Substituir os parâmetros pelos dados do cliente
            stmt.setInt(1, cliente.getIdCliente());
            stmt.setString(2, cliente.getNome());
            stmt.setString(3, cliente.getTelefone());

            // Executar o comando de inserção no banco
            stmt.executeUpdate();

            // Exibir mensagem de confirmação
            System.out.println("Cliente inserido com sucesso!");
        }
    }

    public List<Cliente> listar() throws SQLException {
        // Criar uma lista para armazenar os clientes
        List<Cliente> lista = new ArrayList<>();

        // Definir o comando SQL para buscar os clientes no banco
        String sql = "SELECT ID_CLIENTE, Nome, Telefone FROM Clientes";

        // Abrir conexão com o banco de dados e criar o Statement para executar o SQL
        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             // Executar a consulta e armazenar no ResultSet
             ResultSet rs = stmt.executeQuery(sql)) {

            // Percorrer os resultados retornados pelo banco
            while (rs.next()) {
                // Criar um novo objeto Cliente
                Cliente cliente = new Cliente();

                // Recuperar os dados do ResultSet e atribuir ao objeto
                cliente.setIdCliente(rs.getInt("ID_CLIENTE"));
                cliente.setNome(rs.getString("Nome"));
                cliente.setTelefone(rs.getString("Telefone"));

                // Adicionar o objeto Cliente na lista
                lista.add(cliente);
            }
        }
        // Retornar a lista de clientes
        return lista;
    }

    public void atualizar(Cliente cliente) throws SQLException {
        // Definir o comando SQL de atualização com parâmetros (?)
        String sql = "UPDATE Clientes SET Nome = ?, Telefone = ? WHERE ID_CLIENTE = ?";

        // Abrir conexão com o banco de dados e criar o PreparedStatement usando o SQL
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Substituir os parâmetros pelos dados do cliente
            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getTelefone());
            stmt.setInt(3, cliente.getIdCliente());

            // Executar o comando de atualização no banco
            stmt.executeUpdate();

            // Exibir mensagem de confirmação
            System.out.println("Cliente atualizado com sucesso!");
        }
    }

    public void deletar(int id) throws SQLException {
        // Definir o comando SQL de remoção com parâmetro (?)
        String sql = "DELETE FROM Clientes WHERE ID_CLIENTE = ?";

        // Abrir conexão com o banco de dados e criar o PreparedStatement usando o SQL
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Substituir o parâmetro pelo id do cliente
            stmt.setInt(1, id);

            // Executar o comando de exclusão no banco
            stmt.executeUpdate();

            // Exibir mensagem de confirmação
            System.out.println("Cliente deletado com sucesso!");
        }
    }
}