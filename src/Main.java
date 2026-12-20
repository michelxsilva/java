import entities.Pessoa;
import repository.PessoaRepository;
import services.Imprimir;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        PessoaRepository repository = new PessoaRepository();


        boolean open = true;
        while (open){
            Scanner sc = new Scanner(System.in);
            sc.useLocale(Locale.US);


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
            if(opccoes == cadastrar){

                System.out.println("Quantas pessoas deseja cadastrar ?");
                int contPessoas = sc.nextInt();
                for (int i = 0; i < contPessoas; i++) {
                    int id = i + 1;
                    System.out.println("Informe o nome :");
                    String nome = sc.next();
                    System.out.println("Informe a idade :");
                    int idade = sc.nextInt();
                    System.out.println("Informe o genero :");
                    char  genero = sc.next().charAt(0);
                    System.out.println("Informe a altura :");
                    double altura = sc.nextDouble();

                    Pessoa pessoa = new Pessoa(id, nome, idade, genero, altura);
                    repository.criarPessoa(pessoa);
                }
            }
            if(opccoes == listar){
                System.out.println("Lista de pessoas");
                repository.listarPessoas();
            }
            if (opccoes == buscarPorNome){
                System.out.println("Informe o nome da pessoa:");
                String nome = sc.next();
                repository.pessoaEncontrada(nome);
            }
            if (opccoes == buscarPorId){
                System.out.println("Informe o id da pessoa:");
                int id = sc.nextInt();
                repository.buscarPorId(id);
            }

            if(opccoes == sair){

                open = false;
                System.out.println("Sistema encerrado até logo");
            }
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