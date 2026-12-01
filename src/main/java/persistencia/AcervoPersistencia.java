package persistencia;

import modelo.Item;
import modelo.KitComponentes;
import modelo.Notebook;
import modelo.Projetor;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;

public class AcervoPersistencia {

    private final String caminhoArquivo = "dados/acervo.csv";

    public void salvar(Item item){
        String tipo = item.getClass().getSimpleName();
        // Inclui o estado de disponibilidade (true/false) separado por ponto e vírgula
        String linha = tipo + ";" + item.getPatrimonio() + ";" + item.getDescricao() + ";" + item.isDisponivel();

        // O 'true' garante a inserção no final do arquivo (append)
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(caminhoArquivo, true))) {
            bw.write(linha);
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Erro ao salvar item no acervo: " + e.getMessage());
        }
    }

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

                    // Lê a disponibilidade se existir no arquivo (se não houver, assume true por segurança)
                    boolean disponivel = true;
                    if (partes.length >= 4) {
                        disponivel = Boolean.parseBoolean(partes[3].trim());
                    }

                    if (tipo.equalsIgnoreCase("Notebook")) {
                        itens.add(new Notebook(patrimonio, descricao, disponivel));
                    } else if (tipo.equalsIgnoreCase("Projetor")) {
                        itens.add(new Projetor(patrimonio, descricao, disponivel));
                    } else if (tipo.equalsIgnoreCase("KitComponentes") || tipo.equalsIgnoreCase("Kit de Componentes")) {
                        itens.add(new KitComponentes(patrimonio, descricao, disponivel));
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo de acervo: " + e.getMessage());
        }
        return itens;
    }

    public void deletar(String patrimonio){
        // Pega todos os itens atuais do arquivo
        ArrayList<Item> itens = listar("dados/acervo.csv");

        // Remove o item da lista cujo patrimônio corresponda ao informado
        itens.removeIf(item -> item.getPatrimonio().equals(patrimonio));

        // O 'false' no FileWriter faz com que o arquivo seja sobrescrito inteiramente com a lista atualizada
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("dados/acervo.csv", false))) {
            for (Item item : itens) {
                String tipo = item.getClass().getSimpleName();
                // Grava também o estado atualizado da disponibilidade ao reescrever
                String linha = tipo + ";" + item.getPatrimonio() + ";" + item.getDescricao() + ";" + item.isDisponivel();
                bw.write(linha);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao atualizar o acervo após exclusão: " + e.getMessage());
        }
    }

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

    public void atualizarDisponibilidade(Item itemAtualizado) {
        String caminho = "dados/acervo.csv";
        ArrayList<String> linhas = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(caminho))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                if (!linha.trim().isEmpty() && !linha.startsWith("#")) {
                    String[] partes = linha.split(";");
                    // partes[1] é o patrimônio
                    if (partes.length >= 4 && partes[1].equalsIgnoreCase(itemAtualizado.getPatrimonio())) {
                        linha = partes[0] + ";" + partes[1] + ";" + partes[2] + ";" + itemAtualizado.isDisponivel();
                    }
                }
                linhas.add(linha);
            }
        } catch (IOException e) {
            throw new RuntimeException("Erro ao ler o acervo para atualização: " + e.getMessage());
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(caminho, false))) {
            for (String l : linhas) {
                bw.write(l);
                bw.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException("Erro ao atualizar disponibilidade no acervo: " + e.getMessage());
        }
    }
}
