package curso.java.introducao;

public class EstruturasCondicionais {

    public static void main(String[] args) {
        /* Estruturas Condicionais
         if (condição){execução} - se
        else if (condição){execução} - se não se
        else { execução } - se não

        Operador Ternario
         */
        double salario = 500;
        //Metodo comum
        if(salario > 500){
            System.out.println("Eu vou doar 500 reais");
        } else{
            System.out.println( "Eu não posso doar");
        }

        //Com operador Ternario
        String resultado = salario > 500 ? "Eu vou doar 500 reais" : "Eu não posso doar";
        System.out.println(resultado);
        //Switch
        byte dia  = 8;

        switch (dia){
            case 1:
                System.out.println("Domingo");
                break;
            case 2:
                System.out.println("Segunda");
                break;
            case 3:
                System.out.println("Terça");
                break;
            case 4:
                System.out.println("Quarta");
                break;
            case 5:
                System.out.println("Quinta");
                break;
            case 6:
                System.out.println("Sexta");
                break;
            case 7:
                System.out.println("Sabado");
                break;
            default:
                System.out.println("Opção inválida");
                break;
        }

    }
}
