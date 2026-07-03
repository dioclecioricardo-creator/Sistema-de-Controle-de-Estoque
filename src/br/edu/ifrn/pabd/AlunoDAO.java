
package br.edu.ifrn.pabd;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlunoDAO {

    private String url = "jdbc:mysql://localhost:3306/escola";
    private String user = "root";
    private String password = "1234567";
    
    //Como aqui trataremos diretamento com o banco de dados,
    //é uma boa prática usar o tratamento de exceção próprios para o SQL:
    //public void funcao(argumento) throws SQLException{

    public void inserir(Aluno aluno) throws SQLException {

        // Definir o comando SQL de inserção com parâmetros (?)
    	String sql = "INSERT INTO aluno (nome, idade) VALUES (?, ?)";
        // Abrir conexão com o banco de dados
    	Connection conn = DriverManager.getConnection(url, user, password);
        // Criar o PreparedStatement usando o SQL
    	PreparedStatement stmt = conn.prepareStatement(sql);
        // Substituir o primeiro parâmetro pelo nome do aluno
    	stmt.setString(1, aluno.getNome());
        // Substituir o segundo parâmetro pela idade do aluno
    	stmt.setInt(2, aluno.getIdade());
        // Executar o comando de inserção no banco
    	stmt.executeUpdate();
        // Exibir mensagem de confirmação
    	System.out.println("Aluno inserido!");
    }	

    public List<Aluno> listar() throws SQLException {

        // Criar uma lista para armazenar os alunos
    	List<Aluno> listaAlunos = new ArrayList<>();
        // Definir o comando SQL para buscar os alunos no banco
    	String sql = "SELECT * FROM aluno";
        // Abrir conexão com o banco de dados
    	Connection conn = DriverManager.getConnection(url, user, password);
        // Criar o Statement para executar o SQL
    	PreparedStatement stmt = conn.prepareStatement(sql);
        // Executar a consulta e armazenar no ResultSet
    	ResultSet rs = stmt.executeQuery("SELECT * FROM alunos");
        // Percorrer os resultados retornados pelo banco
        // while (rs.next()) {
    	 while (rs.next()) {

            // Criar um novo objeto Aluno
    		 Aluno aluno = new Aluno();
            // Recuperar o id do ResultSet e atribuir ao objeto
    		 int id = rs.getInt("aluno"); 
            // Recuperar o nome do ResultSet e atribuir ao objeto
    		 String nome = rs.getString("nome");
            // Recuperar a idade do ResultSet e atribuir ao objeto
    		 int idade = rs.getInt("idade");
            // Adicionar o objeto Aluno na lista
    		 listaAlunos.add(aluno);
         }

        // Retornar a lista de alunos
    		 return listaAlunos;
   }


    public void atualizar(Aluno aluno) throws SQLException {

        // Definir o comando SQL de atualização com parâmetros (?)
        String sql = "UPDATE aluno SET nome = ?, idade = ? WHERE id = ?";   
        // Abrir conexão com o banco de dados
        Connection conn = DriverManager.getConnection(url, user, password);       
        // Criar o PreparedStatement usando o SQL
        PreparedStatement stmt = conn.prepareStatement(sql);       
        // Substituir o primeiro parâmetro pelo nome do aluno
        stmt.setString(1, aluno.getNome());    
        // Substituir o segundo parâmetro pela idade do aluno
        stmt.setInt(2, aluno.getIdade());  
        // Substituir o terceiro parâmetro pelo id do aluno
        stmt.setInt(3, aluno.getId()); // Certifique-se de que sua classe Aluno possui o método getId()      
        // Executar o comando de atualização no banco
        stmt.executeUpdate();   
        // Exibir mensagem de confirmação
        System.out.println("Aluno atualizado com sucesso!");
    }
    
    public void deletar(int id) throws SQLException {

        // Definir o comando SQL de remoção com parâmetro (?)
        String sql = "DELETE FROM aluno WHERE id = ?";
        
        // Abrir conexão com o banco de dados
        Connection conn = DriverManager.getConnection(url, user, password);
        
        // Criar o PreparedStatement usando o SQL
        PreparedStatement stmt = conn.prepareStatement(sql);
        
        // Substituir o parâmetro pelo id do aluno
        stmt.setInt(1, id);
        
        // Executar o comando de exclusão no banco
        stmt.executeUpdate();
        
        // Exibir mensagem de confirmação
        System.out.println("Aluno deletado com sucesso!");
    }
}