package persistencia;

import modelo.Emprestimo;
import modelo.Item;
import modelo.Pessoa;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Objects;

public class EmprestimoPersistencia {

    // Caminho do arquivo
    private final String caminhoArquivo = "dados/emprestimos.csv";

    public void salvar(Emprestimo emprestimo){
        String dataDevolucao = (emprestimo.getDataDevolucaoReal() != null) ? emprestimo.getDataDevolucaoReal().toString() : "";

        String linha = emprestimo.getItem().getPatrimonio() + ";" +
                emprestimo.getPessoa().getMatricula() + ";" +
                emprestimo.getDataEmprestimo() + ";" +
                emprestimo.getDataPrevisao() + ";" +
                dataDevolucao;

        // O 'true' garante a inserção no final do arquivo (append)
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(caminhoArquivo, true))) {
            bw.write(linha);
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Erro ao salvar empréstimo: " + e.getMessage());
        }
    }

    public ArrayList<Emprestimo> listar(){
        ArrayList<Emprestimo> emprestimos = new ArrayList<>();

        // Instancia as persistências para conseguir buscar os objetos completos de Item e Pessoa
        AcervoPersistencia acervoPersistencia = new AcervoPersistencia();
        PessoaPersistencia pessoaPersistencia = new PessoaPersistencia();

        ArrayList<Item> acervo = acervoPersistencia.listar("dados/acervo.csv");
        ArrayList<Pessoa> pessoas = pessoaPersistencia.listar("dados/pessoas.csv");

        try (BufferedReader br = new BufferedReader(new FileReader(caminhoArquivo))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                linha = linha.trim();
                if (linha.isEmpty() || linha.startsWith("#")) {
                    continue;
                }

                String[] partes = linha.split(";");
                if (partes.length >= 4) {
                    String patrimonio = partes[0].trim();
                    String matricula = partes[1].trim();
                    LocalDate dataEmprestimo = LocalDate.parse(partes[2].trim());
                    LocalDate dataPrevisao = LocalDate.parse(partes[3].trim());

                    LocalDate dataDevolucaoReal = null;
                    if (partes.length >= 5 && !partes[4].trim().isEmpty()) {
                        dataDevolucaoReal = LocalDate.parse(partes[4].trim());
                    }

                    // Busca o item e a pessoa correspondentes nas listas
                    Item item = acervoPersistencia.buscar(patrimonio, acervo);
                    Pessoa pessoa = pessoaPersistencia.buscar(matricula, pessoas);

                    if (item != null && pessoa != null) {
                        Emprestimo emprestimo = new Emprestimo(item, pessoa);
                        emprestimo.setDataEmprestimo(dataEmprestimo);
                        emprestimo.setDataPrevisao(dataPrevisao);
                        emprestimo.setDataDevolucaoReal(dataDevolucaoReal);

                        emprestimos.add(emprestimo);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Aviso: Arquivo de empréstimos não encontrado ou vazio. Será gerado ao salvar.");
        }
        return emprestimos;
    }

    public void RegistrarDevolução(Emprestimo emprestimo) {
        ArrayList<Emprestimo> lista = listar();

        // Sobrescreve o arquivo inteiro atualizando o empréstimo devolvido
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(caminhoArquivo, false))) {
            // Escreve o cabeçalho descritivo padrão do arquivo
            bw.write("# patrimonio,matricula,dataEmprestimo,dataPrevisao,dataDevolucaoReal");
            bw.newLine();

            for (Emprestimo e : lista) {
                // Se for o empréstimo correspondente, atualiza a data real de devolução
                if (e.getItem().getPatrimonio().equals(emprestimo.getItem().getPatrimonio()) &&
                        e.getPessoa().getMatricula().equals(emprestimo.getPessoa().getMatricula()) &&
                        e.getDataEmprestimo().equals(emprestimo.getDataEmprestimo())) {
                    e.setDataDevolucaoReal(emprestimo.getDataDevolucaoReal());
                }

                String dataDev = (e.getDataDevolucaoReal() != null) ? e.getDataDevolucaoReal().toString() : "";
                String linha = e.getItem().getPatrimonio() + ";" +
                        e.getPessoa().getMatricula() + ";" +
                        e.getDataEmprestimo() + ";" +
                        e.getDataPrevisao() + ";" +
                        dataDev;
                bw.write(linha);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao registrar devolução no arquivo: " + e.getMessage());
        }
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
