import java.util.ArrayList;
import java.util.Scanner;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Principal {

    public static void salvarNoBanco(Aluno aluno) {
        String url = "jdbc:mysql://localhost:3306/gestao_alunos";
        String usuario = "root";
        String senha = "SUA_SENHA_AQUI"; 

        String sql = "INSERT INTO alunos (nome, email, curso) VALUES (?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(url, usuario, senha);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, aluno.getNome());
            pstmt.setString(2, aluno.getEmail());
            pstmt.setString(3, aluno.getCurso());
            
            pstmt.executeUpdate();
            System.out.println("-> [DATABASE]: Aluno salvo com sucesso no MySQL!");

        } catch (Exception e) {
            System.out.println("-> [ERRO]: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        ArrayList<Aluno> listaAlunos = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int opcao = 0;

        System.out.println("--- Sistema de Gestão Acadêmica ---");

        while (opcao != 3) {
            System.out.println("\n1. Cadastrar Aluno\n2. Listar Todos\n3. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); 

            if (opcao == 1) {
                System.out.print("Nome: ");
                String nome = scanner.nextLine();
                System.out.print("Email: ");
                String email = scanner.nextLine();
                System.out.print("Curso: ");
                String curso = scanner.nextLine();

                Aluno novoAluno = new Aluno(nome, email, curso);
                listaAlunos.add(novoAluno);

                salvarNoBanco(novoAluno);

            } else if (opcao == 2) {
                System.out.println("\n-- Lista de Alunos --");
                for (Aluno a : listaAlunos) {
                    System.out.println(a);
                }
            }
        }
        scanner.close();
    }
}