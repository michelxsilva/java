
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

        while (open) {

            System.out.println("=== SISTEMA DE PESSOAS ===");
            System.out.println(
                    "1 - Cadastrar Pessoa\n" +
                            "2 - Listar pessoas\n" +
                            "3 - Buscar por nome\n" +
                            "4 - Buscar por id\n" +
                            "5 - Atualizar Usuário\n" +
                            "6 - Remover Usuário\n" +
                            "0 - Sair"
            );

            int opcoes = sc.nextInt();

            switch (opcoes) {

                case 1:
                    System.out.println("Quantas pessoas deseja cadastrar?");
                    int contPessoas = sc.nextInt();
                    sc.nextLine();

                    for (int i = 0; i < contPessoas; i++) {

                        int id = repository.gerarNovoId();

                        System.out.println("Informe o nome:");
                        String nome = sc.nextLine();

                        System.out.println("Informe a idade:");
                        int idade = sc.nextInt();

                        System.out.println("Informe o gênero:");
                        char genero = sc.next()
                                .toUpperCase(Locale.ROOT)
                                .charAt(0);

                        System.out.println("Informe a altura:");
                        double altura = sc.nextDouble();
                        sc.nextLine();

                        Pessoa pessoa = new Pessoa(
                                id, nome, idade, genero, altura
                        );

                        repository.criarPessoa(pessoa);

                        if (i < contPessoas - 1) {
                            System.out.println("Informe os dados da próxima pessoa.");
                        }
                    }
                    break;

                case 2:
                    System.out.println("Lista de pessoas");
                    repository.listarPessoas();
                    break;

                case 3:
                    sc.nextLine();

                    System.out.println("Informe o nome da pessoa:");
                    String nome = sc.nextLine();

                    repository.pessoaEncontrada(nome);
                    break;

                case 4:
                    System.out.println("Informe o ID da pessoa:");
                    int id = sc.nextInt();

                    repository.pessoaEncontradaPorId(id);
                    break;

                case 5:
                    sc.nextLine();

                    System.out.println("*** ATUALIZAR DADOS ***");

                    System.out.println("Informe o nome:");
                    String nomeAtualizado = sc.nextLine();

                    System.out.println("Informe a idade:");
                    int idadeAtualizada = sc.nextInt();

                    System.out.println("Informe o gênero:");
                    char generoAtualizado = sc.next()
                            .toUpperCase(Locale.ROOT)
                            .charAt(0);

                    System.out.println("Informe a altura:");
                    double alturaAtualizada = sc.nextDouble();
                    sc.nextLine();

                    Pessoa pessoa = repository.atualizarPessoa(
                            nomeAtualizado,
                            idadeAtualizada,
                            generoAtualizado,
                            alturaAtualizada
                    );

                    if (pessoa != null) {
                        System.out.println("Dados atualizados com sucesso!");
                        System.out.println(pessoa);
                    } else {
                        System.out.println("Pessoa não encontrada!");
                    }
                    break;

                case 6:
                    sc.nextLine();

                    System.out.println("Remover usuário");
                    System.out.println("Informe o nome da pessoa:");

                    String nomeRemovido = sc.nextLine();

                    boolean removida = repository.removerPessoa(nomeRemovido);

                    if (removida) {
                        System.out.println("Pessoa removida com sucesso!");
                    } else {
                        System.out.println("Pessoa não encontrada!");
                    }
                    break;

                case 0:
                    open = false;
                    System.out.println("Sistema encerrado. Até logo!");
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        }

        sc.close();
    }
}
