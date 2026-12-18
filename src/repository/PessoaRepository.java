package repository;

import entities.Pessoa;

import java.time.Period;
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


}
