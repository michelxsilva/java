import entities.Pessoa;
import repository.PessoaRepository;
import services.Imprimir;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        boolean open = true;
        while (open){
            Scanner sc = new Scanner(System.in);
            Locale locale = Locale.US;

            System.out.println("=== SISTEMA DE PESSOAS ===");


            int cadastrar = 1;
            int listar = 2;
            int buscarPorNome = 3;
            int buscarPorId = 4;
            int sair = 0;
            System.out.println("1 - Cadastrar Pessoa\n" +
                    "2 - Listar pessoas \n" +
                    "3 - Buscar por nome \n" +
                    "4 - Buscar por id \n" +
                    "0 - Sair ");

            int opccoes = sc.nextInt();


                   }

       /* Pessoa pessoa = new Pessoa("Michel", 36, 'M', 1.76);
        Pessoa pessoa1 = new Pessoa("Arthur", 6, 'M', 1.00);
        Pessoa pessoa2 = new Pessoa("Sofia", 5, 'F', 1.00);
        Pessoa pessoa3 = new Pessoa("Paula", 30, 'F', 1.65);

        PessoaRepository repository = new PessoaRepository();
        repository.criarPessoa(pessoa);
        repository.criarPessoa(pessoa1);
        repository.criarPessoa(pessoa2);
        repository.criarPessoa(pessoa3);
       // repository.listarPessoas();
        repository.pessoaEncontrada("Michel");*/






    }
}