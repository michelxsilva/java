package entities;

public class EstudanteEntitie {
    private String nome;
    private int idade;
    private char turno;
    public static String turma = "3º ano";

    // construtor
    public EstudanteEntitie(String nome, int idade, char turno) {
        this.nome = nome;
        this.idade = idade;
        this.turno = turno;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public char getTurno() {
        return turno;
    }

    public void setTurno(char turno) {
        this.turno = turno;
    }

    public String getTurma() {
        return EstudanteEntitie.turma;
    }

    public static void setTurma(String turma) {
        EstudanteEntitie.turma = turma;
    }
    public void imprimir(){
        System.out.println(this.nome);
        System.out.println(this.idade);
        System.out.println(this.turno);
        System.out.println(turma);
    }
}
