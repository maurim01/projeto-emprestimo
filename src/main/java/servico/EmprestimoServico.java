package servico;

import modelo.Emprestimo;
import modelo.Item;
import modelo.Pessoa;
import persistencia.EmprestimoPersistencia;
import persistencia.PessoaPersistencia;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class EmprestimoServico {

    private final EmprestimoPersistencia emprestimoPersistencia;
    private final PessoaServico pessoaServico;
    private final AcervoServico acervoServico;

    public EmprestimoServico(EmprestimoPersistencia emprestimoPersistencia, PessoaServico pessoaServico, AcervoServico acervoServico) {
        this.emprestimoPersistencia = emprestimoPersistencia;
        this.pessoaServico = pessoaServico;
        this.acervoServico = acervoServico;
    }

    public void salvar(Emprestimo emprestimo){
        if(emprestimo.getItem().isDisponivel()){
            //Pessoa donoDoEmprestimo = pessoaServico.buscar(emprestimo.getPessoa().getMatricula());
            //donoDoEmprestimo.adicionarEmprestimo(emprestimo);
            Item itemEmprestado = acervoServico.buscar(emprestimo.getItem().getPatrimonio());
            acervoServico.editarDisponibilidade(itemEmprestado, false);
            emprestimoPersistencia.salvar(emprestimo);
        }else{
            System.out.println("Não tem item disponivel");
        }
    }

    public ArrayList<Emprestimo> listar(){
        return emprestimoPersistencia.listar();
    }

    public void RegistrarDevolucao(Emprestimo emprestimo){
        if(emprestimo.getItem() != null){
            emprestimo.setDataDevolucaoReal(LocalDate.now()); // atribui a dataDevolucaoReal a data atual
            double valorMulta = emprestimo.getItem().calcularValorMulta(diasAtraso(emprestimo));
            //Pessoa donoDoEmprestimo = pessoaServico.buscar(emprestimo.getPessoa().getMatricula());
            //donoDoEmprestimo.removerEmprestimo(emprestimo);
            Item itemEmprestado = acervoServico.buscar(emprestimo.getItem().getPatrimonio());
            acervoServico.editarDisponibilidade(itemEmprestado, true);
            emprestimoPersistencia.RegistrarDevolucao(emprestimo);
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
