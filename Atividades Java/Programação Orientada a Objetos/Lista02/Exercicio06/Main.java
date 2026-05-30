public class Main {
    public static void main(String[] args) {

        Professor professor = new Professor("Lucas");
        Universidade universidade = new Universidade("Newton", professor);
        universidade.informacao();
    }
}