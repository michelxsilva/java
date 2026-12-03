package services;

import entities.EstudanteEntitie;
import entities.Pessoa;


public class Imprimir {
    private Pessoa pessoa;
    private EstudanteEntitie estudanteEntitie;
    
    public Imprimir(Pessoa pessoa) {
        this.pessoa = pessoa;
    }

    public Imprimir(Pessoa pessoa, EstudanteEntitie estudanteEntitie) {
     this(pessoa);
     this.estudanteEntitie = estudanteEntitie;
    }

    public Pessoa getPessoa() {
        return pessoa;
    }

    public void setPessoa(Pessoa pessoa) {
        this.pessoa = pessoa;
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
