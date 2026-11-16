package main;

import introducaoclasses.domain.Carro;

public class CarroMain {
    public static void main(String[] args) {

        Carro carro = new Carro();
        carro.nome = "Fusca Bala";
        carro.modelo = "Fusca";
        carro.ano = 1968;
        System.out.println("NOME: " + carro.nome + ", \n" +
                "MODELO: "  + carro.modelo + ", \n" +
                "ANO: " + carro.ano + "." );
    }
}
