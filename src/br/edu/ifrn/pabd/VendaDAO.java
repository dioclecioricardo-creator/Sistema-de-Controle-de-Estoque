package br.edu.ifrn.pabd;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VendaDAO {

    private String url = "jdbc:mysql://localhost:3306/Bellaluna";
    private String user = "prof";
    private String password = "1234";

    public void inserir(Venda venda) throws SQLException {
        // Atualizado para incluir ID_Funcionario
        String sql = "INSERT INTO Vendas (identificador, Data, Hora, ID_CLIENTE, Codigo, ID_Funcionario) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, venda.getIdentificador());
            stmt.setDate(2, java.sql.Date.valueOf(venda.getData())); 
            stmt.setTime(3, java.sql.Time.valueOf(venda.getHora())); 
            stmt.setInt(4, venda.getIdCliente());
            stmt.setInt(5, venda.getCodigo());
            stmt.setInt(6, venda.getIdFuncionario()); // <-- Novo campo adicionado

            stmt.executeUpdate();
            System.out.println("Venda inserida com sucesso!");
        }
    }

    public List<Venda> listar() throws SQLException {
        List<Venda> lista = new ArrayList<>();

        // Atualizado para buscar ID_Funcionario
        String sql = "SELECT identificador, Data, Hora, ID_CLIENTE, Codigo, ID_Funcionario FROM Vendas";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Venda venda = new Venda();

                venda.setIdentificador(rs.getString("identificador"));
                venda.setData(rs.getDate("Data").toLocalDate());
                venda.setHora(rs.getTime("Hora").toLocalTime());
                venda.setIdCliente(rs.getInt("ID_CLIENTE"));
                venda.setCodigo(rs.getInt("Codigo"));
                venda.setIdFuncionario(rs.getInt("ID_Funcionario")); // <-- Novo campo adicionado

                lista.add(venda);
            }
        }
        return lista;
    }

    public void atualizar(Venda venda) throws SQLException {
        // Atualizado para alterar também o ID_Funcionario se necessário
        String sql = "UPDATE Vendas SET Data = ?, Hora = ?, ID_CLIENTE = ?, Codigo = ?, ID_Funcionario = ? WHERE identificador = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDate(1, java.sql.Date.valueOf(venda.getData()));
            stmt.setTime(2, java.sql.Time.valueOf(venda.getHora()));
            stmt.setInt(3, venda.getIdCliente());
            stmt.setInt(4, venda.getCodigo());
            stmt.setInt(5, venda.getIdFuncionario()); // <-- Novo campo adicionado
            stmt.setString(6, venda.getIdentificador());

            stmt.executeUpdate();
            System.out.println("Venda atualizada com sucesso!");
        }
    }

    public void deletar(String identificador) throws SQLException {
        String sql = "DELETE FROM Vendas WHERE identificador = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, identificador);

            stmt.executeUpdate();
            System.out.println("Venda deletada com sucesso!");
        }
    }
}