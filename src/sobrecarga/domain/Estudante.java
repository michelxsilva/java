package sobrecarga.domain;

public class Estudante {
    private String nome;
    private int idade;
    private char turno;
    private String turma;

    public void init(String nome, int idade, char turno){
        this.nome = nome;
        this.idade = idade;
        this.turno = turno;

    }
    public void init(String nome, int idade, char turno, String turma){
        this.init(nome, idade, turno);
        this.turma = turma;

    }
    public void imprimir(){
        System.out.println(this.nome);
        System.out.println(this.idade);
        System.out.println(this.turno);
        System.out.println(this.turma);

    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void setTurno(char turno) {
        this.turno = turno;
    }

    public void setTurma(String turma) {
        this.turma = turma;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public char getTurno() {
        return turno;
    }

    public String getTurma() {
        return turma;
    }
}

