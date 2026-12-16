package services;

import entities.Pessoa;

public class Imprimir {

    public static void imprimirPessoa(Pessoa pessoa){
        System.out.println(pessoa);
        System.out.println("Ano de Nascimento " + pessoa.anoNascimento());    }
}
