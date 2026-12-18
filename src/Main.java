import entities.Pessoa;
import repository.PessoaRepository;
import services.Imprimir;

public class Main {
    public static void main(String[] args) {

        Pessoa pessoa = new Pessoa("Michel", 36, 'M', 1.76);
        Pessoa pessoa1 = new Pessoa("Arthur", 6, 'M', 1.00);
        Pessoa pessoa2 = new Pessoa("Sofia", 5, 'F', 1.00);
        Pessoa pessoa3 = new Pessoa("Paula", 30, 'F', 1.65);

        PessoaRepository repository = new PessoaRepository();
        repository.criarPessoa(pessoa);
        repository.criarPessoa(pessoa1);
        repository.criarPessoa(pessoa2);
        repository.criarPessoa(pessoa3);
        repository.listarPessoas();



    }
}