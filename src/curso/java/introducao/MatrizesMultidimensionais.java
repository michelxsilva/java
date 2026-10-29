package curso.java.introducao;

public class MatrizesMultidimensionais {
    public static void main(String[] args) {
        // 1, 2, 3, 4 ,5 Meses
        // 31, 28, 31 , 30 dias

        int[][] dias = new int[3][3];

        dias[0][0] = 31;
        dias[0][1] = 28;
        dias[0][2] = 30;

        dias[1][0] = 31;
        dias[1][1] = 28;
        dias[1][2] = 30;

        for (int i = 0; i < dias.length; i++) {
            for (int j = 0; j < dias[i].length; j++) {
                System.out.println(dias[i][j]);
            }
        }

        //Inicializando de outras formas
         int[][] arrayInt = new int[3][];

        arrayInt[0] = new int[2];
        arrayInt[1] = new int[3];
        arrayInt[2] = new int[4];
        arrayInt[2][0] = 1;
        for (int[] arrayBase: arrayInt){
            System.out.println("\n----");

            for (int base:  arrayBase){
                System.out.print(base + " ");
            }

        }


    }
}
