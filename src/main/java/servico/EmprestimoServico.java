package servico;

import modelo.Emprestimo;
import modelo.Item;
import modelo.Pessoa;
import persistencia.EmprestimoPersistencia;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class EmprestimoServico {

    private EmprestimoPersistencia emprestimoPersistencia;

    public void salvar(Emprestimo emprestimo){
        if(emprestimo.getItem().isDisponivel() == true){
            emprestimo.setDataEmprestimo(LocalDate.now()); // atribui a dataEmprestimo a data atual
            emprestimoPersistencia.salvar(emprestimo);
        }else{
            System.out.println("Não tem item disponivel");
        }
    }

    public ArrayList<Emprestimo> listar(){
        return emprestimoPersistencia.listar();
    }

    public void RegistrarDevolução(Emprestimo emprestimo){
    }
}
