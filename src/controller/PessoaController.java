package controller;

import entities.Pessoa;
import services.Imprimir;

public class PessoaController {
    public static void main(String[] args) {
        Pessoa pessoa1 = new Pessoa( "Michel",36,'M');
        Pessoa pessoa2 = new Pessoa("Paula", 30, 'F');


        Pessoa[] Pessoa = new Pessoa[]{pessoa1, pessoa2};
        for (Pessoa pessoa: Pessoa){
            Imprimir imprimir = new Imprimir(pessoa);
            imprimir.imprimirPessoa();
        }


    }
}
