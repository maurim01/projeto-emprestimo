package modelo;

import java.util.ArrayList;

public class Pessoa {

    private String nome;
    private String matricula;
    private ArrayList<Emprestimo> emprestimos;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public ArrayList<Emprestimo> getEmprestimos() {
        return emprestimos;
    }

    public void setEmprestimos(ArrayList<Emprestimo> emprestimos) {
        this.emprestimos = emprestimos;
    }

    public void adicionarEmprestimo(Emprestimo emprestimo){
        this.emprestimos.add(emprestimo);
    }

    public void removerEmprestimo(Emprestimo emprestimo){
        this.emprestimos.remove(emprestimo);
    }

    @Override
    public String toString() {
        return "Pessoa{" +
            "nome='" + nome + '\'' +
                ", matricula='" + matricula + '\'' +
                ", emprestimos=" + emprestimos +
                '}';
    }
}
