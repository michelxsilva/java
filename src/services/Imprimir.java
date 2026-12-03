package services;

import entities.EstudanteEntitie;
import entities.PessoaEntitie;


public class Imprimir {
    private PessoaEntitie pessoaEntitie;
    private EstudanteEntitie estudanteEntitie;
    
    public Imprimir(PessoaEntitie pessoaEntitie) {
        this.pessoaEntitie = pessoaEntitie;
    }

    public Imprimir(PessoaEntitie pessoaEntitie, EstudanteEntitie estudanteEntitie) {
     this(pessoaEntitie);
     this.estudanteEntitie = estudanteEntitie;
    }

    public PessoaEntitie getPessoa() {
        return pessoaEntitie;
    }

    public void setPessoa(PessoaEntitie pessoaEntitie) {
        this.pessoaEntitie = pessoaEntitie;
    }

    public EstudanteEntitie getEstudante() {
        return estudanteEntitie;
    }

    public void setEstudante(EstudanteEntitie estudanteEntitie) {
        this.estudanteEntitie = estudanteEntitie;
    }

    public void imprimirPessoa(){

        System.out.println(this.getPessoa());
    }

}
