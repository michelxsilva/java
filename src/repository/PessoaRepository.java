
package repository;

import entities.Pessoa;

import java.util.ArrayList;

public class PessoaRepository {

    private final ArrayList<Pessoa> pessoas = new ArrayList<>();

    private int proximoId = 1;

    // CADASTRAR
    public void criarPessoa(Pessoa pessoa) {
        pessoas.add(pessoa);
    }

    // LISTAR
    public void listarPessoas() {
        for (Pessoa pessoa : pessoas) {
            System.out.println(pessoa);
        }
    }

    // BUSCAR POR NOME
    public Pessoa buscarPorNome(String nome) {

        for (Pessoa pessoa : pessoas) {
            if (nome.equalsIgnoreCase(pessoa.getNome())) {
                return pessoa;
            }
        }

        return null;
    }

    // BUSCAR POR ID
    public Pessoa buscarPorId(int id) {

        for (Pessoa pessoa : pessoas) {
            if (pessoa.getId() == id) {
                return pessoa;
            }
        }

        return null;
    }

    // EXIBIR PESSOA ENCONTRADA POR NOME
    public void pessoaEncontrada(String nome) {

        Pessoa pessoa = this.buscarPorNome(nome);

        if (pessoa != null) {
            System.out.println("Pessoa localizada: " + pessoa);
        } else {
            System.out.println("Pessoa não encontrada.");
        }
    }

    // EXIBIR PESSOA ENCONTRADA POR ID
    public void pessoaEncontradaPorId(int id) {

        Pessoa pessoa = this.buscarPorId(id);

        if (pessoa != null) {
            System.out.println("Pessoa localizada: " + pessoa);
        } else {
            System.out.println("Pessoa não encontrada.");
        }
    }

    // ATUALIZAR TODOS OS DADOS
    public Pessoa atualizarPessoa(
            String nome,
            Integer idade,
            Character genero,
            Double altura
    ) {

        Pessoa pessoa = this.buscarPorNome(nome);

        if (pessoa != null) {

            pessoa.setIdade(idade != null ? idade : pessoa.getIdade());
            pessoa.setSexo(genero != null ? genero : pessoa.getSexo());
            pessoa.setAltura(altura != null ? altura : pessoa.getAltura());

            return pessoa;
        }

        return null;
    }

    // ATUALIZAR IDADE E GÊNERO
    public Pessoa atualizarPessoa(
            String nome,
            Integer idade,
            Character genero
    ) {

        Pessoa pessoa = this.buscarPorNome(nome);

        if (pessoa != null) {

            pessoa.setIdade(idade != null ? idade : pessoa.getIdade());
            pessoa.setSexo(genero != null ? genero : pessoa.getSexo());

            return pessoa;
        }

        return null;
    }

    // ATUALIZAR IDADE
    public Pessoa atualizarPessoa(String nome, Integer idade) {

        Pessoa pessoa = this.buscarPorNome(nome);

        if (pessoa != null) {

            pessoa.setIdade(idade != null ? idade : pessoa.getIdade());

            return pessoa;
        }

        return null;
    }

    // ATUALIZAR NOME
    public Pessoa atualizarPessoa(String nomeAtual, String nomeNovo) {

        Pessoa pessoa = this.buscarPorNome(nomeAtual);

        if (pessoa != null) {

            pessoa.setNome(nomeNovo != null ? nomeNovo : pessoa.getNome());

            return pessoa;
        }

        return null;
    }

    // REMOVER
    public boolean removerPessoa(String nome) {

        Pessoa pessoa = this.buscarPorNome(nome);

        if (pessoa != null) {
            return pessoas.remove(pessoa);
        }

        return false;
    }

    // GERAR ID
    public int gerarNovoId() {
        return proximoId++;
    }
}
