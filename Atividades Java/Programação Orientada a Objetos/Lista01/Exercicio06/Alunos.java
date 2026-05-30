public class Alunos {
    private int registroAcademico;
    private String cpf;
    private String nome;
    private double notasFinais[];
    private int faltas[];

    public Alunos(int registroAcademico, String cpf, String nome) {
        this.registroAcademico = registroAcademico;
        this.cpf = cpf;
        this.nome = nome;
        this.notasFinais = new double[4];
        this.faltas = new int[4];
    }

    public int getRegistroAcademico() {
        return registroAcademico;
    }

    public void setRegistroAcademico(int registroAcademico) {
        this.registroAcademico = registroAcademico;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setNotas(int disciplinas, double nota) {
        if(disciplinas < 4) {
            this.notasFinais[disciplinas] = nota;
        }
    }

    public void setFaltas(int disciplinas, int falta) {
        if(disciplinas < 4) {
            this.faltas[disciplinas] = falta;
        }
    }

    public double calcularMedia() {
        double soma = 0;
        for (double nota : notasFinais) {
            soma += nota;
        }
        return soma / notasFinais.length;
    }

    public String calcularSituacao() {
        for(int i = 0; i < 4; i++) {
            if(notasFinais[i] < 60 || faltas[i] > 4) {
                return "Reprovado";
            }
        }
        return "Aprovado";
    }
}
