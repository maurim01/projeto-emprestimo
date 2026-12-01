package ui;

import modelo.*;
import persistencia.AcervoPersistencia;
import persistencia.EmprestimoPersistencia;
import persistencia.PessoaPersistencia;
import servico.AcervoServico;
import servico.EmprestimoServico;
import servico.PessoaServico;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== SISTEMA DE CONTROLE DE EMPRÉSTIMOS (LABORATÓRIO) ===\n");
        PessoaServico  pessoaServico = new PessoaServico(new PessoaPersistencia());
        AcervoServico acervoServico = new AcervoServico(new AcervoPersistencia());
        EmprestimoServico emprestimoServico = new EmprestimoServico(new EmprestimoPersistencia(), new AcervoPersistencia());

       ArrayList<Item> acervo = acervoServico.listar();
       ArrayList<Pessoa> pessoas = pessoaServico.listar();
       ArrayList<Emprestimo> emprestimos = emprestimoServico.listar();

        boolean isFuncionando = true;
        while(isFuncionando){
            try {
                System.out.println("=== MENU ===\n1- Listar Acervo\n2- Cadastrar item\n3 - Listar Pessoa\n4 - Realizar Emprestimo" +
                        "\n5 - Listar Emprestimos\n6 - Registrar Devolução\n0 - Sair");
                System.out.println("Digite sua opção: ");
                int opcao = sc.nextInt();
                sc.nextLine();

                switch (opcao) {
                    case 1:
                        ArrayList<Item> itens = acervoServico.listar();
                        if (itens == null || itens.isEmpty()) {
                            System.out.println("Não itens no acervo");
                            break;
                        }
                        System.out.println("Lista de itens do acervo:");
                        for (Item i : itens) {
                            System.out.println(i.toString());
                            System.out.println("------------");
                        }
                        break;
                    case 2:
                        System.out.println("Cadastro de item");
                        Item item = null;
                        System.out.println("Insira o patrimonio do item: ");
                        String patrimonio = sc.nextLine();
                        System.out.println("Insira a descrição do item: ");
                        String descricao = sc.nextLine();
                        System.out.println("Tipo do item\n1 - Notebook\n2 - Projetor\n3 - Kit de componentes");
                        System.out.println("Insira sua opção: ");
                        int escolha = sc.nextInt();
                        sc.nextLine();
                        switch (escolha) {
                            case 1:
                                item = new Notebook(patrimonio, descricao);
                                break;
                            case 2:
                                item = new Projetor(patrimonio, descricao);
                                break;
                            case 3:
                                item = new KitComponentes(patrimonio, descricao);
                                break;
                            default:
                                System.out.println("Insira uma opção válida");
                        }
                        if (item != null) {
                            acervoServico.salvar(item);
                            System.out.println("Item cadastrado com sucesso!");
                        }
                        break;
                    case 3:
                        pessoas = pessoaServico.listar();
                        if (pessoas == null || pessoas.isEmpty()) {
                            System.out.println("Não há pessoas cadastradas");
                            break;
                        }
                        System.out.println("Lista de pessoas:");
                        for (Pessoa p : pessoas) {
                            System.out.println("---------------------");
                            System.out.println("Nome: " + p.getNome());
                            System.out.println("Matrícula: " + p.getMatricula());
                        }
                        break;
                    case 4:
                        System.out.println("Realizar Emprestimo: ");
                        System.out.println("Insira a matricula da pessoa: ");
                        String matricula = sc.nextLine();
                        System.out.println("Insira o patrimonio do item: ");
                        patrimonio = sc.nextLine();

                        if (pessoaServico.buscar(matricula) == null || acervoServico.buscar(patrimonio) == null) {
                            System.out.println("Informações inválidas!");
                            break;
                        }
                        Emprestimo ep = new Emprestimo(acervoServico.buscar(patrimonio), pessoaServico.buscar(matricula));
                        emprestimoServico.salvar(ep);
                        break;
                    case 5:
                        emprestimos = emprestimoServico.listar();
                        if (emprestimos == null || emprestimos.isEmpty()) {
                            System.out.println("Não há uma lista de emprestimo disponivel.");
                            break;
                        }
                        System.out.println("Lista de emprestimos:");
                        for (Emprestimo e : emprestimos) {
                            System.out.println(e.toString());
                        }
                        break;
                    case 6:
                        System.out.println("Registo de devolução:");
                        System.out.println("Digite o patrimonio do item: ");
                        patrimonio = sc.nextLine();

                        if (acervoServico.buscar(patrimonio) == null) {
                            System.out.println("Este item não esta no acervo!");
                            break;
                        }
                        emprestimos = emprestimoServico.listar();
                        if (emprestimos == null || emprestimos.isEmpty()) {
                            System.out.println("Não há emprestimos.");
                            break;
                        }
                        Emprestimo emprestimoEncontrado = null;
                        for (Emprestimo e : emprestimos) {
                            if (e.getItem().getPatrimonio().equalsIgnoreCase(patrimonio) && e.getDataDevolucaoReal() == null) {
                                emprestimoEncontrado = e;
                                break;
                            }
                        }
                        if (emprestimoEncontrado != null) {
                            emprestimoServico.RegistrarDevolucao(emprestimoEncontrado);
                            break;
                        } else {
                            System.out.println("Item não encontrado.");
                            break;
                        }

                    case 0:
                        System.out.println("Obrigado por utilizar nosso sistema!");
                        System.out.println("Saindo...");
                        isFuncionando = false;
                        break;
                    default:
                        System.out.println("Insira uma opção válida!");
                }
            }catch (IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        }
        sc.close();
    }

}