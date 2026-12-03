package controller;

import entities.EstudanteEntitie;

public class EstudanteController {
    public static void main(String[] args) {
        EstudanteEntitie estudanteEntitie = new EstudanteEntitie("João", 36, 'T');
        EstudanteEntitie estudanteEntitie1 = new EstudanteEntitie("Maria", 13, 'T');
        EstudanteEntitie.turma = "4º ano"; // Modificadores Static não precisa ser instanciado
        estudanteEntitie.imprimir();
        estudanteEntitie1.imprimir();


    }
}
