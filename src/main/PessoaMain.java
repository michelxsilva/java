package main;

import introducaoclasses.domain.Pessoa;

public class PessoaMain {
    public static void main(String[] args) {
        Pessoa pessoa1 = new Pessoa();
        Pessoa pessoa2 = new Pessoa();
        Impressora impressora = new Impressora();


        pessoa1.setNome("Michel");
        pessoa1.setIdade(36);
        pessoa1.setSexo('M');
        pessoa2.setNome("Paula");
        pessoa2.setIdade(30);
        pessoa2.setSexo('F');
        impressora.imprimePessoa(pessoa1);
        impressora.imprimePessoa(pessoa2);





    }
}
