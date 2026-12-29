
package entities;

import java.time.LocalDate;

public class Pessoa {

    private int id;
    private String nome;
    private int idade;
    private char sexo;
    private double altura;

    // CONSTRUTOR
    public Pessoa(int id, String nome, int idade, char sexo, double altura) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
        this.sexo = sexo;
        this.altura = altura;
    }

    // GETTERS E SETTERS
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    // CALCULAR ANO DE NASCIMENTO
    public int anoNascimento() {
        return LocalDate.now().getYear() - idade;
    }

    // EXIBIR OBJETO
    @Override
    public String toString() {
        return "Pessoa {" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", idade=" + idade +
                ", sexo=" + sexo +
                ", altura=" + altura +
                '}';
    }
}
