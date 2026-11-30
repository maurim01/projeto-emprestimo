package persistencia;

import modelo.Item;
import modelo.KitComponentes;
import modelo.Notebook;
import modelo.Projetor;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;

public class AcervoPersistencia {

    public void salvar(Item item){}

    public ArrayList<Item> listar(String caminhoArquivo) {
        ArrayList<Item> itens = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(caminhoArquivo))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                linha = linha.trim();
                // Ignora linhas vazias ou comentários iniciados com #
                if (linha.isEmpty() || linha.startsWith("#")) {
                    continue;
                }
                String[] partes = linha.split(";");
                if (partes.length >= 3) {
                    String tipo = partes[0].trim();
                    String patrimonio = partes[1].trim();
                    String descricao = partes[2].trim();

                    if (tipo.equalsIgnoreCase("Notebook")) {
                        itens.add(new Notebook(patrimonio, descricao));
                    } else if (tipo.equalsIgnoreCase("Projetor")) {
                        itens.add(new Projetor(patrimonio, descricao));
                    } else if (tipo.equalsIgnoreCase("Kit de Componentes")) {
                        itens.add(new KitComponentes(patrimonio, descricao));
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo de acervo: " + e.getMessage());
        }
        return itens;
    }

    public void deletar(){}

    public Item buscar(String patrimonio, ArrayList<Item> listaItem){
        if (patrimonio == null || patrimonio.trim().isEmpty()){
            throw new IllegalArgumentException("O patrimonio não pode estar vazio");
        }
        for(Item item : listaItem){
            if(Objects.equals(item.getPatrimonio(), patrimonio)){
                return item;
            }
        }
        return null;
    }
}
