public class Estudante extends Pessoa {
    private String curso;

    public Estudante(String nome, int idade, int id, String curso) {
        super(nome, idade, id);
        this.curso = curso;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public void mostrarInformacoes() {
        System.out.println("\nInformações do aluno:");
        System.out.println("Nome: " + getNome());
        System.out.println("Idade: " + getIdade());
        System.out.println("ID: " + getId());
        System.out.println("Curso: " + getCurso());
    }
}
