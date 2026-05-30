public class Universidade {
    private String nome;
    private Professor professor;

    public Universidade(String nome, Professor professor) {
        this.nome = nome;
        this.professor = professor;
    }

    public void informacao() {
        System.out.println("\nUniversidade: " + nome);
        System.out.println("Professor: " + professor.getNome());
    }
}
