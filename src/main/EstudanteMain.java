package main;

import introducaoclasses.domain.Estudante;

public class EstudanteMain {
    public static void main(String[] args) {
        Estudante estudante = new Estudante("João", 36, 'T');
        Estudante estudante1 = new Estudante("Maria", 13, 'T');
        Estudante.turma = "4º ano";
        estudante.imprimir();
        estudante1.imprimir();


    }
}
