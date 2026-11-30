package ui;

import modelo.Emprestimo;
import modelo.Item;
import modelo.Pessoa;
import persistencia.EmprestimoPersistencia;
import persistencia.LeitorArquivos;
import servico.EmprestimoServico;
import java.time.LocalDate;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE CONTROLE DE EMPRÉSTIMOS (LABORATÓRIO) ===\n");

        // 1. Carregar acervo e pessoas dos arquivos CSV
        ArrayList<Item> acervo = LeitorArquivos.carregarAcervo("dados/acervo.csv");
        ArrayList<Pessoa> pessoas = LeitorArquivos.carregarPessoas("dados/pessoas.csv");

        EmprestimoServico servico = new EmprestimoServico();

        // Passo 1: Listar o acervo carregado
        System.out.println("--- LISTA DO ACERVO CARREGADO ---");
        for (Item item : acervo) {
            System.out.println(item);
            System.out.println("--------------------------------------------------");
        }

        if (acervo.isEmpty() || pessoas.isEmpty()) {
            System.out.println("Aviso: Verifique se os arquivos CSV estão na pasta 'dados/'.");
            return;
        }

        Item itemEscolhido = acervo.get(0);
        Pessoa pessoaEscolhida = pessoas.get(0);

        // Passo 2: Criar o objeto Empréstimo e chamar o método salvar existente
        System.out.println("\n--- TENTANDO REALIZAR EMPRÉSTIMO ---");
        Emprestimo novoEmprestimo = new Emprestimo(
                itemEscolhido,
                pessoaEscolhida,
                java.time.LocalDate.now().plusDays(itemEscolhido.getPrazoDias())
        );

        // O método salvar na sua classe de serviço verifica se o item está disponível
        servico.salvar(novoEmprestimo);

        // Passo 3: Listar os empréstimos cadastrados
        System.out.println("\n--- LISTANDO EMPRÉSTIMOS ---");
        ArrayList<Emprestimo> emprestimos = servico.listar();
        if (emprestimos != null) {
            for (Emprestimo e : emprestimos) {
                System.out.println("Empréstimo ativo para o item: " + e.getItem().getDescricao());
            }
        }

        // Passo 4: Registrar a devolução utilizando o método existente
        System.out.println("\n--- REGISTRANDO DEVOLUÇÃO ---");
        servico.RegistrarDevolução(novoEmprestimo);
        System.out.println("Método de devolução chamado com sucesso!");

        System.out.println("\n=== FIM DO ROTEIRO ===");
    }
}