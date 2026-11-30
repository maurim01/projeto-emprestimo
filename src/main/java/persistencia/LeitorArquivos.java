package persistencia;

import modelo.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
//Essa classe vai sair
public class LeitorArquivos {

    public static ArrayList<Item> carregarAcervo(String caminhoArquivo) {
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

    public static ArrayList<Pessoa> carregarPessoas(String caminhoArquivo) {
        ArrayList<Pessoa> pessoas = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(caminhoArquivo))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                linha = linha.trim();
                if (linha.isEmpty() || linha.startsWith("#")) {
                    continue;
                }
                String[] partes = linha.split(";");
                if (partes.length >= 2) {
                    Pessoa p = new Pessoa();
                    p.setMatricula(partes[0].trim());
                    p.setNome(partes[1].trim());
                    pessoas.add(p);
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo de pessoas: " + e.getMessage());
        }
        return pessoas;
    }
}