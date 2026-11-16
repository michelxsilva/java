package main;

import introducaoclasses.domain.Pessoa;

public class Impressora {

    public void imprimePessoa(Pessoa pessoa){
        System.out.println("---------**--------");
        System.out.println(pessoa.getNome());
        System.out.println(pessoa.getIdade());
        System.out.println(pessoa.getSexo());

    }
}
