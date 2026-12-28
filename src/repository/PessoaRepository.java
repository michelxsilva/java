package repository;

import entities.Pessoa;

import java.util.ArrayList;

public class PessoaRepository {
    private final ArrayList<Pessoa> pessoas = new ArrayList<>();
    private int proximoId = 1;

    public void criarPessoa(Pessoa pessoa){

        pessoas.add(pessoa);
    }

    public void listarPessoas(){
        for (Pessoa pessoa : pessoas){
            System.out.println(pessoa);
        }
    }
    public Pessoa buscarPorNome(String nome) {

        for (Pessoa pessoa : pessoas) {

            if (nome.equalsIgnoreCase(pessoa.getNome())) {
                return pessoa;
            }
        }

        return null;
    }
    public Pessoa buscarPorId(int id) {
        for (Pessoa pessoa : pessoas) {
            if (pessoa.getId() == id) {
                return pessoa;
            }
        }

        return null;
    }
    public void pessoaEncontrada(String nome){

        Pessoa pessoa = this.buscarPorNome(nome);
       if (pessoa!= null){
               System.out.println("Pessoa localizada: " + pessoa);
           } else {
               System.out.println("Pessoa não encontrada.");
           }
       }

    public void pessoaEncontradaPorId(int id){

        Pessoa pessoa = this.buscarPorId(id);
        if (pessoa!= null){
            System.out.println("Pessoa localizada: " + pessoa);
        } else {
            System.out.println("Pessoa não encontrada.");
        }
    }
    public Pessoa atualizarPessoa(String nome, Integer idade, Character genero, Double altura){
        Pessoa pessoa = this.buscarPorNome(nome);
        if (pessoa != null) {
            pessoa.setIdade(idade != null ? idade : pessoa.getIdade());
            pessoa.setSexo(genero != null ? genero : pessoa.getSexo());
            pessoa.setAltura(altura != null ? altura : pessoa.getAltura());

            return pessoa;
        }
         return null;
    }
    public void removerPessoa(String nome){
        Pessoa pessoa = this.buscarPorNome(nome);
        if(pessoa != null){
            pessoas.remove(pessoa.getId());
        }

    }
    public int gerarNovoId(){
        return proximoId++;
    }

}
