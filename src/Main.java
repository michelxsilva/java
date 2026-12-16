import entities.Pessoa;
import services.Imprimir;

public class Main {
    public static void main(String[] args) {

        Pessoa pessoa = new Pessoa("Michel", 36, 'M', 1.76);
        Imprimir.imprimirPessoa(pessoa);


        pessoa.setNome("Paula");
        pessoa.setIdade(30);
        pessoa.setSexo('F');
        pessoa.setAltura(1.65);

        Imprimir.imprimirPessoa(pessoa);


    }
}