import entities.Pessoa;
import repository.PessoaRepository;
import java.util.Locale;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        PessoaRepository repository = new PessoaRepository();
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);
        boolean open = true;
        while (open){



            System.out.println("=== SISTEMA DE PESSOAS ===");

            System.out.println("1 - Cadastrar Pessoa\n" +
                    "2 - Listar pessoas \n" +
                    "3 - Buscar por nome \n" +
                    "4 - Buscar por id \n" +
                    "5 - Atualizar Usuário \n" +
                    "6 - Remover Usuário \n" +
                    "0 - Sair \n");

            int opccoes = sc.nextInt();
            switch (opccoes) {
                case 1:
                    System.out.println("Quantas pessoas deseja cadastrar ?");
                    int contPessoas = sc.nextInt();
                    for (int i = 0; i < contPessoas; i++) {
                        int id = repository.gerarNovoId();
                        System.out.println("Informe o nome :");
                        String nome = sc.next();
                        sc.nextLine();
                        System.out.println("Informe a idade :");
                        int idade = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Informe o genero :");
                        char genero = sc.next().toUpperCase(Locale.ROOT).charAt(0);
                        System.out.println("Informe a altura :");
                        sc.nextLine();
                        double altura = sc.nextDouble();
                        Pessoa pessoa = new Pessoa(id, nome, idade, genero, altura);
                        repository.criarPessoa(pessoa);
                        if(contPessoas > 1){
                            System.out.println("Informe os dados da proxima pessoa");
                        }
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
                    repository.pessoaEncontradaPorId(id);
                    break;
                case 5:
                    System.out.println("*** ATUALIZAR DADOS ***");
                    System.out.println("Informe o nome :");
                    String nomeAtualizado = sc.next();
                    sc.nextLine();
                    System.out.println("Informe a idade :");
                    int idadeAtualizada = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Informe o genero :");
                    char generoAtualizado = sc.next().toUpperCase(Locale.ROOT).charAt(0);
                    System.out.println("Informe a altura :");
                    sc.nextLine();
                    double alturaAtualizada = sc.nextDouble();
                    repository.atualizarPessoa(nomeAtualizado, idadeAtualizada,generoAtualizado , alturaAtualizada);
                    System.out.println("Dados atualizados com sucesso !");
                    repository.pessoaEncontrada(nomeAtualizado);
                    break;
                case 6:
                    System.out.println("Remover usuário");
                    System.out.println("Informe o nome da pessoa:");
                    String nomeRemovido = sc.next();
                    repository.removerPessoa(nomeRemovido);
                    System.out.println("Pessoa removida com sucesso ");
                    break;
                case 0:
                    open = false;
                    System.out.println("Sistema encerrado até logo");
                    sc.close();
                    break;
                default:
                    System.out.println("Opção inválida");
                    break;
            }







        }

    }
}






