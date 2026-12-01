package modelo;

import java.time.LocalDate;

public class Emprestimo {
    private Item item;
    private Pessoa pessoa;
    private LocalDate dataEmprestimo;
    private LocalDate dataPrevisao;
    private LocalDate dataDevolucaoReal;

    public Emprestimo(Item item, Pessoa pessoa) {
        this.item = item;
        this.pessoa = pessoa;
        this.dataEmprestimo = LocalDate.now(); //pegar a data atual
        this.dataPrevisao = dataEmprestimo.plusDays(getItem().getPrazoDias()); //pegar a dataEmprestimo e adicionar o prazo do item especifico
    }

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public Pessoa getPessoa() {
        return pessoa;
    }

    public void setPessoa(Pessoa pessoa) {
        this.pessoa = pessoa;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public void setDataEmprestimo(LocalDate dataEmprestimo) {
        this.dataEmprestimo = dataEmprestimo;
    }

    public LocalDate getDataPrevisao() {
        return dataPrevisao;
    }

    public void setDataPrevisao(LocalDate dataPrevisao) {
        this.dataPrevisao = dataPrevisao;
    }

    public LocalDate getDataDevolucaoReal() {
        return dataDevolucaoReal;
    }

    public void setDataDevolucaoReal(LocalDate dataDevolucaoReal) {
        this.dataDevolucaoReal = dataDevolucaoReal;
    }

    @Override
    public String toString() {
        return "Emprestimo: " +
                "\nPessoa - " +
                "Nome: " + pessoa.getNome() +
                " | Matrcula: " + pessoa.getMatricula() +
                "\n-------------------" +
                "\nItem " + item +
                "\nData de devolução real: " + ((dataDevolucaoReal == null) ? "Em aberto" : dataDevolucaoReal) +
                "\nData de previsão: " + dataPrevisao +
                "\nData de empresitimo:" + dataEmprestimo;
    }
}
