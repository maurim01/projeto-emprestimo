package modelo;

import java.time.LocalDate;

public class Emprestimo {
    private Item item;
    private Pessoa pessoa;
    private LocalDate dataEmprestimo;
    private LocalDate dataPrevisao;
    private LocalDate dataDevolucaoReal;

    public Emprestimo(Item item, Pessoa pessoa, LocalDate dataPrevisao) {
        this.item = item;
        this.pessoa = pessoa;
        this.dataPrevisao = dataPrevisao;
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
        return "Emprestimo{" +
                "dataDevolucaoReal=" + dataDevolucaoReal +
                ", dataPrevisao=" + dataPrevisao +
                ", dataEmprestimo=" + dataEmprestimo +
                ", pessoa=" + pessoa +
                ", item=" + item +
                '}';
    }
}
