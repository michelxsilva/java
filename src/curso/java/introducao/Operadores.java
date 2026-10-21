
package curso.java.introducao;

public class Operadores {
    public static void main(String[] args) {

        /*
         * OPERADORES ARITMÉTICOS:
         * +  : Adição
         * -  : Subtração
         * *  : Multiplicação
         * /  : Divisão
         * %  : Resto da divisão/*/
         int num1 = 10;
         int num2 = 20;
         double resultado = (double) num1 / num2; // casting
         System.out.println(resultado);
         /*
         *  OPERADORES RELACIONAIS:
         * <  : Menor que
         * >  : Maior que
         * <= : Menor ou igual a
         * >= : Maior ou igual a
         * == : Igual a
         * != : Diferente de*/

        boolean isDezMaiorQueVinte = 10 > 20;
        boolean isDezMenorQueVinte = 10 < 20;
        boolean isDezIgualVinte = 10 == 20;
        boolean isDezIgualDez = 10 == 10;
        boolean isDezDiferenteDez = 10 != 10;

        System.out.println("isDezMaiorQueVinte " + isDezMaiorQueVinte);
        System.out.println("isDezMenorQueVinte " + isDezMenorQueVinte);
        System.out.println("isDezIgualVinte " + isDezIgualVinte);
        System.out.println("isDezIgualDez " + isDezIgualDez);
        System.out.println("isDezDiferenteDez " + isDezDiferenteDez);

        /*
         * OPERADORES LÓGICOS:
         * && : AND (E)
         * || : OR (OU)
         * !  : NOT (NÃO)*/
        int idade = 35;
        float salario = 3500F;
        boolean isDentroDaLeiMaiorQueTrinta = idade > 30 && salario >= 4612;
        boolean isDentroDaLeiMenorrQueTrinta = idade < 30 && salario >= 3381;

        System.out.println("isDentroDaLeiMaiorQueTrinta " + isDentroDaLeiMaiorQueTrinta);
        System.out.println("isDentroDaLeiMenorrQueTrinta " + isDentroDaLeiMenorrQueTrinta);

        /*
         * OPERADORES DE ATRIBUIÇÃO:
         * =   : Atribuição
         * +=  : Adição e atribuição
         * -=  : Subtração e atribuição
         * *=  : Multiplicação e atribuição
         * /=  : Divisão e atribuição
         * %=  : Resto e atribuição*/


         /*
         * OPERADORES DE INCREMENTO E DECREMENTO:
         * ++ : Incrementa em 1
         * -- : Decrementa em 1
         */


    }
}
