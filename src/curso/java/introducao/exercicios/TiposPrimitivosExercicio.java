package curso.java.introducao.exercicios;

import javax.swing.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/* Pratica
  Crie variaveis para os campos descritos abaixo entra <> e imprima a seguite mensagem .

  Eu <nome> morando no < endereço> confirmo que recebi o salario de < salario > na data <data>

 */
public class TiposPrimitivosExercicio {
    public static void main(String[] args) {
        String nome = "Michel";
        String endereco = "Travessa itainara";
        int numeroCasa = 69;
        double salario = 1621.50;
        LocalDateTime localDateTime = LocalDateTime.now();
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy 'às' HH:mm");
        System.out.printf("Eu %s, morando na %s nº %d, confirmo que recebi o salário de R$ %.2f na data de %s.%n",
                nome, endereco, numeroCasa, salario, localDateTime.format(formatador));
    }
}
