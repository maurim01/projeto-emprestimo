package servico;

import modelo.Item;
import modelo.Pessoa;
import persistencia.PessoaPersistencia;

import java.security.PrivateKey;
import java.util.ArrayList;
import java.util.Objects;

public class PessoaServico {
    private final PessoaPersistencia pessoaPersistencia;

    public PessoaServico(PessoaPersistencia pessoaPersistencia) {
        this.pessoaPersistencia = pessoaPersistencia;
    }

    public void salvar(Pessoa pessoa){
        if(pessoa == null){
            throw new IllegalArgumentException("A pessoa não pode ser nulo.");
        }
        if (buscar(pessoa.getMatricula()) == null){
            pessoaPersistencia.salvar(pessoa);
        }else {
            throw new IllegalArgumentException("Não é possivel salvar a mesma pessoa duas vezes.");
        }
    }
    public ArrayList<Pessoa> listar(){
        return pessoaPersistencia.listar("dados/pessoas.csv");
    }

    public void deletar(Pessoa pessoa){
        
    }

    public Pessoa buscar(String matricula) {
        return pessoaPersistencia.buscar(matricula, listar());
    }
}
