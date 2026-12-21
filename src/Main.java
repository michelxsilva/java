import entities.Pessoa;
import repository.PessoaRepository;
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

            System.out.println("1 - Cadastrar Pessoa\n" +
                    "2 - Listar pessoas \n" +
                    "3 - Buscar por nome \n" +
                    "4 - Buscar por id \n" +
                    "0 - Sair ");

            int opccoes = sc.nextInt();
            switch (opccoes) {
                case 1:
                    System.out.println("Quantas pessoas deseja cadastrar ?");
                    int contPessoas = sc.nextInt();
                    for (int i = 0; i < contPessoas; i++) {
                        int id = i + 1;
                        System.out.println("Informe o nome :");
                        String nome = sc.next();
                        System.out.println("Informe a idade :");
                        int idade = sc.nextInt();
                        System.out.println("Informe o genero :");
                        char genero = sc.next().charAt(0);
                        System.out.println("Informe a altura :");
                        double altura = sc.nextDouble();
                        System.out.println(id);
                        Pessoa pessoa = new Pessoa(id, nome, idade, genero, altura);
                        repository.criarPessoa(pessoa);
                    }
                    break;
                case 2:
                    System.out.println("Lista de pessoas");
                    repository.listarPessoas();
                    break;
                case 3:
                    System.out.println("Informe o nome da pessoa:");
                    String nome = sc.next();
                    repository.pessoaEncontrada(nome);
                    break;
                case 4:
                    System.out.println("Informe o id da pessoa:");
                    int id = sc.nextInt();
                    repository.buscarPorId(id);
                    break;
                case 0:
                    open = false;
                    System.out.println("Sistema encerrado até logo");
                    sc.close();
                default:
                    System.out.println("Opção inválida");
                    break;
            }







        }

    }
}






