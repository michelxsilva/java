package controller;

import entities.PessoaEntitie;
import services.Imprimir;

public class PessoaController {
    public static void main(String[] args) {
        PessoaEntitie pessoaEntitie1 = new PessoaEntitie( "Michel",36,'M');
        PessoaEntitie pessoaEntitie2 = new PessoaEntitie("Paula", 30, 'F');
        Imprimir imprimir = new Imprimir(pessoaEntitie1);

        imprimir.imprimirPessoa();


    }
}
