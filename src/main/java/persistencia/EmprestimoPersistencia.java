package persistencia;

import modelo.Emprestimo;
import modelo.Item;

import java.util.ArrayList;
import java.util.Objects;

public class EmprestimoPersistencia {

    public void salvar(Emprestimo emprestimo){}

    public ArrayList<Emprestimo> listar(){
        return null; //tem que retornar uma lista de emprestimos
    }

    public void RegistrarDevolução(Emprestimo emprestimo) {

    }

    public Emprestimo buscar(Emprestimo emprestimoBuscado, ArrayList<Emprestimo> listaEmprestimo){
        if (emprestimoBuscado == null){
            throw new IllegalArgumentException("O emprestimo não pode estar vazio");
        }
        for(Emprestimo emprestimo : listaEmprestimo){
            try{
                if(Objects.equals(emprestimo, emprestimoBuscado)){
                    return emprestimo;
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        return null;
    }
}
