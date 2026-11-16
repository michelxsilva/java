package metodos.domain;

public class Calculadora {
    //void = vazio
    public void soma(){
        System.out.println(10 +19);
    }
    public void subtracao(){
        System.out.println(21 - 3);
    }
    public void multiplica(int a, int b){
        System.out.println(a * b);
    }
    public double dividir(double a, double b){
        return  a / b;
    }

    // passagem de parametro
    public void alteraDoisnumeros(int num1, int num2){
      //  num1 = 99;
        //num2 = 93;
        System.out.println("Excutando alteraDoisnumero");
        System.out.println("Num 1: "+ num1);
        System.out.println("Num 2: "+ num2);


    }
}

