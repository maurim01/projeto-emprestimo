package servico;

import modelo.Emprestimo;
import modelo.Item;
import modelo.Pessoa;
import persistencia.EmprestimoPersistencia;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class EmprestimoServico {

    private EmprestimoPersistencia emprestimoPersistencia;

    public void salvar(Emprestimo emprestimo){
        if(emprestimo.getItem().isDisponivel()){
            emprestimoPersistencia.salvar(emprestimo);
        }else{
            System.out.println("Não tem item disponivel");
        }
    }

    public ArrayList<Emprestimo> listar(){
        return emprestimoPersistencia.listar();
    }

    public void RegistrarDevolução(Emprestimo emprestimo){
        if(emprestimo.getItem() != null){
            emprestimo.setDataDevolucaoReal(LocalDate.now()); // atribui a dataDevolucaoReal a data atual
            double valorMulta = emprestimo.getItem().calcularValorMulta(diasAtraso(emprestimo));
            emprestimoPersistencia.deletar(emprestimo);
        }else{
            System.out.println("precisa ter um item");
        }
    }

    public int diasAtraso(Emprestimo emprestimo){
        int diasDiferencaReal = (int) ChronoUnit.DAYS.between(emprestimo.getDataPrevisao(), emprestimo.getDataDevolucaoReal());//método que calcula a diferença de dias
        if (diasDiferencaReal > 0){
            return diasDiferencaReal;
        }else{
            return 0;
        }
    }
}
