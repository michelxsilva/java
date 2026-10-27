package curso.java.introducao;

public class EstruturasDeRepeticao {
    public static void main(String[] args) {
        // while, do while e for
        int count = 0;
        while(count < 10){
            //while ( enquanto )  : retorna um valor booleano
            System.out.println("While " + count);
            count++; //incrementa
        }
        count = 0;
        do {
            //do (faça)
            System.out.println("Do - while " + count);
            count++;

        } while (count < 10);

        for(int i = 0; i < 10; i++){
            System.out.println("for :" +i);

        }

    }

}
