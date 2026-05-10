public class Aluno {
    private String nome;
    private String email;
    private String curso;

    public Aluno(String nome, String email, String curso) {
        this.nome = nome;
        this.email = email;
        this.curso = curso;
    }

    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public String getCurso() { return curso; }

    @Override
    public String toString() {
        return "Nome: " + nome + " | Email: " + email + " | Curso: " + curso;
    }
}