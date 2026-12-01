package servico;

import modelo.Item;
import persistencia.AcervoPersistencia;

import java.util.ArrayList;
import java.util.Objects;

public class AcervoServico {
    private final AcervoPersistencia acervoPersistencia;

    public AcervoServico(AcervoPersistencia acervoPersistencia) {
        this.acervoPersistencia = acervoPersistencia;
    }

    public void salvar(Item item){
        if(item == null){
            throw new IllegalArgumentException("O item não pode ser nulo.");
        }
        if (buscar(item.getPatrimonio()) == null){
            acervoPersistencia.salvar(item);
        }else {
            throw new IllegalArgumentException("Não é possivel salvar o mesmo item duas vezes.");
        }
    }

    public ArrayList<Item> listar(){
        return acervoPersistencia.listar("dados/acervo.csv");
    }

    public void editarDisponibilidade(Item item, boolean disponivel){
        try{
            Item itemNovo = item;
            deletar(item);
            itemNovo.setDisponivel(disponivel);
            salvar(itemNovo);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao editar disponibilidade");
        }
    }

    public void deletar(Item item){
        if (Objects.equals(item, buscar(item.getPatrimonio()))){
            acervoPersistencia.deletar(item.getPatrimonio());
        }else{
            throw new IllegalArgumentException("Não é possivel deletar o item que não existe");
        }
    }

    public Item buscar(String patrimonio){
        return acervoPersistencia.buscar(patrimonio, listar());
    }
}
