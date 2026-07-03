package br.edu.ifrn.pabd;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VendaDAO {

    private String url = "jdbc:mysql://localhost:3306/Bellaluna";
    private String user = "prof";
    private String password = "1234";

    public void inserir(Venda venda) throws SQLException {
        // Definir o comando SQL de inserção com parâmetros (?)
        String sql = "INSERT INTO Vendas (identificador, Data, Hora, ID_CLIENTE, Codigo) VALUES (?, ?, ?, ?, ?)";

        // Abrir conexão com o banco de dados e criar o PreparedStatement usando o SQL
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Substituir os parâmetros pelos dados da venda
            stmt.setString(1, venda.getIdentificador());
            stmt.setDate(2, java.sql.Date.valueOf(venda.getData())); // Assume tipo LocalDate no Java
            stmt.setTime(3, java.sql.Time.valueOf(venda.getHora())); // Assume tipo LocalTime no Java
            stmt.setInt(4, venda.getIdCliente());
            stmt.setInt(5, venda.getCodigo());

            // Executar o comando de inserção no banco
            stmt.executeUpdate();

            // Exibir mensagem de confirmação
            System.out.println("Venda inserida com sucesso!");
        }
    }

    public List<Venda> listar() throws SQLException {
        // Criar uma lista para armazenar as vendas
        List<Venda> lista = new ArrayList<>();

        // Definir o comando SQL para buscar as vendas no banco
        String sql = "SELECT identificador, Data, Hora, ID_CLIENTE, Codigo FROM Vendas";

        // Abrir conexão com o banco de dados e criar o Statement para executar o SQL
        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             // Executar a consulta e armazenar no ResultSet
             ResultSet rs = stmt.executeQuery(sql)) {

            // Percorrer os resultados retornados pelo banco
            while (rs.next()) {
                // Criar um novo objeto Venda
                Venda venda = new Venda();

                // Recuperar os dados do ResultSet e atribuir ao objeto
                venda.setIdentificador(rs.getString("identificador"));
                venda.setData(rs.getDate("Data").toLocalDate());
                venda.setHora(rs.getTime("Hora").toLocalTime());
                venda.setIdCliente(rs.getInt("ID_CLIENTE"));
                venda.setCodigo(rs.getInt("Codigo"));

                // Adicionar o objeto Venda na lista
                lista.add(venda);
            }
        }
        // Retornar a lista de vendas
        return lista;
    }

    public void atualizar(Venda venda) throws SQLException {
        // Definir o comando SQL de atualização com parâmetros (?)
        String sql = "UPDATE Vendas SET Data = ?, Hora = ?, ID_CLIENTE = ?, Codigo = ? WHERE identificador = ?";

        // Abrir conexão com o banco de dados e criar o PreparedStatement usando o SQL
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Substituir os parâmetros pelos dados da venda
            stmt.setDate(1, java.sql.Date.valueOf(venda.getData()));
            stmt.setTime(2, java.sql.Time.valueOf(venda.getHora()));
            stmt.setInt(3, venda.getIdCliente());
            stmt.setInt(4, venda.getCodigo());
            stmt.setString(5, venda.getIdentificador());

            // Executar o comando de atualização no banco
            stmt.executeUpdate();

            // Exibir mensagem de confirmação
            System.out.println("Venda atualizada com sucesso!");
        }
    }

    public void deletar(String identificador) throws SQLException {
        // Definir o comando SQL de remoção com parâmetro (?)
        String sql = "DELETE FROM Vendas WHERE identificador = ?";

        // Abrir conexão com o banco de dados e criar o PreparedStatement usando o SQL
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Substituir o parâmetro pelo identificador da venda
            stmt.setString(1, identificador);

            // Executar o comando de exclusão no banco
            stmt.executeUpdate();

            // Exibir mensagem de confirmação
            System.out.println("Venda deletada com sucesso!");
        }
    }
}