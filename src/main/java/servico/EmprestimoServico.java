package servico;

import modelo.Emprestimo;
import modelo.Item;
import modelo.Pessoa;
import persistencia.AcervoPersistencia;
import persistencia.EmprestimoPersistencia;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class EmprestimoServico {

    // Inicializando diretamente aqui para evitar o valor null e rodar no main:
    private final EmprestimoPersistencia emprestimoPersistencia;
    private final AcervoPersistencia acervoPersistencia;

    public EmprestimoServico(EmprestimoPersistencia emprestimoPersistencia, AcervoPersistencia acervoPersistencia) {
        this.emprestimoPersistencia = emprestimoPersistencia;
        this.acervoPersistencia = acervoPersistencia;
    }

    public void salvar(Emprestimo emprestimo){
        if(emprestimo.getItem().isDisponivel()){

            emprestimo.getItem().setDisponivel(false);
            emprestimoPersistencia.salvar(emprestimo);
            acervoPersistencia.atualizarDisponibilidade(emprestimo.getItem());
        }else{
            System.out.println("Não tem item disponivel");
        }
    }

    public ArrayList<Emprestimo> listar(){
        return emprestimoPersistencia.listar();
    }

    public void RegistrarDevolucao(Emprestimo emprestimo){
        if(emprestimo.getItem() != null){
            emprestimo.getItem().setDisponivel(true);
            emprestimo.setDataDevolucaoReal(LocalDate.now()); // atribui a dataDevolucaoReal a data atual
            double valorMulta = emprestimo.getItem().calcularValorMulta(diasAtraso(emprestimo));
            emprestimoPersistencia.RegistrarDevolucao(emprestimo);
            acervoPersistencia.atualizarDisponibilidade(emprestimo.getItem());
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
    //Objects.equals(10, 10L)
    public Emprestimo buscar(Emprestimo emprestimo){
        return emprestimoPersistencia.buscar(emprestimo, listar());
    }
}
