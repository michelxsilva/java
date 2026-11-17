package introducaoclasses.domain;

public class Estudante {
    private String nome;
    private int idade;
    private char turno;
    public static String turma = "3º ano";
    {
        System.out.println("Bloco de inicialização");
    }

    // construtor
    public Estudante(String nome, int idade, char turno) {
        this.nome = nome;
        this.idade = idade;
        this.turno = turno;
    }
    //sobrecarga de construtor
    public Estudante(String nome, int idade, char turno, String turma){
        this(nome, idade, turno);
        Estudante.turma = turma;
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
        return Estudante.turma;
    }

    public static void setTurma(String turma) {
        Estudante.turma = turma;
    }
    public void imprimir(){
        System.out.println(this.nome);
        System.out.println(this.idade);
        System.out.println(this.turno);
        System.out.println(turma);
    }
}
