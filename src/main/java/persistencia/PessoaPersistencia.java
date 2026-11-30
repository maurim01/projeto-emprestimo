package persistencia;

import modelo.Pessoa;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;

public class PessoaPersistencia {

    public void salvar(Pessoa pessoa){
        String linha = pessoa.getMatricula() + ";" + pessoa.getNome();

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("dados/pessoas.csv", true))) {
            bw.write(linha);
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Erro ao salvar pessoa: " + e.getMessage());
        }
    }

    public ArrayList<Pessoa> listar(String caminhoArquivo) {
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

    public void deletar(String matricula){
        ArrayList<Pessoa> pessoas = listar("dados/pessoas.csv");
        pessoas.removeIf(p -> p.getMatricula().equals(matricula));

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("dados/pessoas.csv", false))) {
            for (Pessoa p : pessoas) {
                bw.write(p.getMatricula() + ";" + p.getNome());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao atualizar arquivo de pessoas: " + e.getMessage());
        }
    }

    public Pessoa buscar(String matricula, ArrayList<Pessoa> listaPessoas){
        if (matricula == null || matricula.trim().isEmpty()){
            throw new IllegalArgumentException("A matricula não pode estar vazio");
        }
        for(Pessoa pessoa : listaPessoas){
            if(Objects.equals(pessoa.getMatricula(), matricula)){
                return pessoa;
            }
        }
        return null;
    }
}
