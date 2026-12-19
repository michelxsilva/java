package repository;

import entities.Pessoa;

import java.util.ArrayList;

public class PessoaRepository {
    private final ArrayList<Pessoa> pessoas = new ArrayList<>();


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
    public Pessoa buscarPorId(int id){
        for (Pessoa pessoa: pessoas){
            if(id == pessoa.getId()){
                return pessoa;
            }
        }
        return  null;
    }
    public void pessoaEncontrada(String nome){

        Pessoa pessoa = this.buscarPorNome(nome);
       if (pessoa!= null){
               System.out.println("Pessoa localizada: " + pessoa);
           } else {
               System.out.println("Pessoa não encontrada.");
           }
       }


}
