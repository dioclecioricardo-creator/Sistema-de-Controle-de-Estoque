package br.edu.ifrn.pabd;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FuncionarioDAO {

    private String url = "jdbc:mysql://localhost:3306/Bellaluna";
    private String user = "root";
    private String password = "123456";

    public void inserir(Funcionario funcionario) throws SQLException {
        // Definir o comando SQL de inserção com parâmetros (?)
        String sql = "INSERT INTO Funcionarios (ID_Funcionario, Nome, Cargo) VALUES (?, ?, ?)";

        // Abrir conexão com o banco de dados e criar o PreparedStatement usando o SQL
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Substituir os parâmetros pelos dados do funcionario
            stmt.setInt(1, funcionario.getIdFuncionario());
            stmt.setString(2, funcionario.getNome());
            stmt.setString(3, funcionario.getCargo());

            // Executar o comando de inserção no banco
            stmt.executeUpdate();

            // Exibir mensagem de confirmação
            System.out.println("Funcionário inserido com sucesso!");
        }
    }

    public List<Funcionario> listar() throws SQLException {
        // Criar uma lista para armazenar os funcionários
        List<Funcionario> lista = new ArrayList<>();

        // Definir o comando SQL para buscar os funcionários no banco
        String sql = "SELECT ID_Funcionario, Nome, Cargo FROM Funcionarios";

        // Abrir conexão com o banco de dados e criar o Statement para executar o SQL
        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             // Executar a consulta e armazenar no ResultSet
             ResultSet rs = stmt.executeQuery(sql)) {

            // Percorrer os resultados retornados pelo banco
            while (rs.next()) {
                // Criar um novo objeto Funcionario
                Funcionario funcionario = new Funcionario();

                // Recuperar os dados do ResultSet e atribuir ao objeto
                funcionario.setIdFuncionario(rs.getInt("ID_Funcionario"));
                funcionario.setNome(rs.getString("Nome"));
                funcionario.setCargo(rs.getString("Cargo"));

                // Adicionar o objeto Funcionario na lista
                lista.add(funcionario);
            }
        }
        // Retornar a lista de funcionários
        return lista;
    }

    public void atualizar(Funcionario funcionario) throws SQLException {
        // Definir o comando SQL de atualização com parâmetros (?)
        String sql = "UPDATE Funcionarios SET Nome = ?, Cargo = ? WHERE ID_Funcionario = ?";

        // Abrir conexão com o banco de dados e criar o PreparedStatement usando o SQL
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Substituir os parâmetros pelos dados do funcionario
            stmt.setString(1, funcionario.getNome());
            stmt.setString(2, funcionario.getCargo());
            stmt.setInt(3, funcionario.getIdFuncionario());

            // Executar o comando de atualização no banco
            stmt.executeUpdate();

            // Exibir mensagem de confirmação
            System.out.println("Funcionário atualizado com sucesso!");
        }
    }

    public void deletar(int id) throws SQLException {
        // Definir o comando SQL de remoção com parâmetro (?)
        String sql = "DELETE FROM Funcionarios WHERE ID_Funcionario = ?";

        // Abrir conexão com o banco de dados e criar o PreparedStatement usando o SQL
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Substituir o parâmetro pelo id do funcionário
            stmt.setInt(1, id);

            // Executar o comando de exclusão no banco
            stmt.executeUpdate();

            // Exibir mensagem de confirmação
            System.out.println("Funcionário deletado com sucesso!");
        }
    }
}