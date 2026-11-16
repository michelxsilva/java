package main;

import sobrecarga.domain.Estudante;

public class EstudanteMain {
    public static void main(String[] args) {
        Estudante estudante = new Estudante();

        estudante.init("João", 36, 'T', "3º ano");
        estudante.imprimir();

    }
}
