package persistencia;

import modelo.Item;
import modelo.Notebook;

import java.util.ArrayList;
import java.util.Objects;

public class NotebookPersistencia {

    private ArrayList<Notebook> notebooks = new ArrayList<>();

    public void salvar(Notebook nt){
        if(nt == null){
            throw new IllegalArgumentException("O item não pode ser nulo.");
        }
        for(Notebook n : notebooks){
            if(buscar(nt.getPatrimonio()) != null){
                throw new IllegalArgumentException("Não é possivel salvar o mesmo item duas vezes.");
            }
        }
        notebooks.add(nt);
    }
    public ArrayList<Notebook> listar(){
        if(notebooks == null){ // não pode retornar nula
            notebooks.clear();
            return notebooks;
        }
        ArrayList<Notebook> nt = new ArrayList<>(notebooks);
        return nt; //retorna uma copia
    }
    public Notebook buscar(String patrimonio){
        if (patrimonio == null || patrimonio.trim().isEmpty()){
            throw new IllegalArgumentException("O patrimonio não pode estar vazio");
        }
        for(Notebook nt : notebooks){
            if(Objects.equals(nt.getPatrimonio(), patrimonio)){
                return nt;
            }
        }
        return null;
    }

    public void deletar(){}
}
