package main;

import metodos.domain.Calculadora;

public class CalculadoraMain {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();
        calculadora.soma();
        System.out.println("Finalizando Teste");
        calculadora.subtracao();
        calculadora.multiplica(2, 5);

        System.out.println(calculadora.dividir(2, 5));


        int a = 1;
        int b = 2;
        calculadora.alteraDoisnumeros(a, b);
        System.out.println("Executando na classe");
        System.out.println("Num 1: "+ a);
        System.out.println("Num 2: "+ b);
    }
}
