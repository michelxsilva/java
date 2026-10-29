package main;

import introducaoclasses.domain.Pessoa;

public class PessoMain {
    public static void main(String[] args) {
        Pessoa pessoa = new Pessoa();

        pessoa.nome = "Michel";
        pessoa.idade = 36;
        pessoa.sexo = 'M';
        System.out.println(pessoa.nome);
        System.out.println(pessoa.idade);
        System.out.println(pessoa.sexo);

    }
}
