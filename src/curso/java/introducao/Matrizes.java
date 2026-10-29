package curso.java.introducao;

public class Matrizes {
    public static void main(String[] args) {

        // byte, short, int, float, long, double 0
        // char '\u0000' ' '
        // boolean false
        // String null
        String[] nomes = new String[4];// array é um objeto.
        /*idades[0] = 1;
        idades[1] = 2;
        idades[2] = 3;*/
        nomes[0] = "João";
        nomes[1] = "Maria";
        nomes[2] = "Daniel";
        nomes[3] = "Sara";

       /* System.out.println(nomes[0]);
        System.out.println(nomes[1]);
        System.out.println(nomes[2]);*/

        for (int i = 0; i < nomes.length; i++) {
            System.out.println(nomes[i]);

        }
        // formas diferentes de declarar array
        int[] numero1 = new int[5];
        int[] numero2 = {1, 2, 3};
        int[] numero3 = new int[]{1, 2, 3, 4};

        System.out.println(numero1.length);
        System.out.println(numero2.length);
        System.out.println(numero3.length);

        for (int i = 0; i < numero1.length; i++) {
            System.out.println(numero1[i]);
        }

        //for eache
        for (int n : numero3){
            System.out.println(n);
        }
    }
}
