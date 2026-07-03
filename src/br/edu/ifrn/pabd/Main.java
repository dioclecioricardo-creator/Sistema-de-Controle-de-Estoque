package br.edu.ifrn.pabd;

import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {

        AlunoDAO dao = new AlunoDAO();

        Aluno novo = new Aluno();
        novo.setNome("Carlos");
        novo.setIdade(21);
        dao.inserir(novo);

        List<Aluno> alunos = dao.listar();
        System.out.println("Lista de alunos:");
        for (Aluno a : alunos) {
            System.out.println(a.getId() + " - " + a.getNome() + " - " + a.getIdade());
        }

        Aluno atualizar = new Aluno();
        atualizar.setId(1);
        atualizar.setNome("Carlos Silva");
        atualizar.setIdade(22);
        dao.atualizar(atualizar);

        dao.deletar(2);
    }
}
