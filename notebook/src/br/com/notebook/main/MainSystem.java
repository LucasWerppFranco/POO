package br.com.notebook.main;

import br.com.notebook.model.Notebook;
import java.util.Scanner;

public class MainSystem {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Notebook myNotebook = new Notebook();
        Notebook yourNotebook = new Notebook();

        int opcao;

        do {

            System.out.println("\n===== MENU NOTEBOOK =====");
            System.out.println("1 - Ver saída padrão");
            System.out.println("2 - Atualizar processador do meu notebook");
            System.out.println("3 - Atualizar armazenamento do meu notebook");
            System.out.println("4 - Instalar sistema operacional no meu notebook");
            System.out.println("5 - Exibir informações do meu notebook");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:
                    myNotebook.atualizarProcessador("Intel i7 Core");
                    myNotebook.atualizarArmazenamento("1TB");
                    myNotebook.instalarSistemaOperacional("Arch Linux");

                    yourNotebook.atualizarProcessador("AMD Ryzen 7 5700");
                    yourNotebook.atualizarArmazenamento("500GB");
                    yourNotebook.instalarSistemaOperacional("Windows 11");

                    System.out.println("\n--- Saída de dados: Notebooks ---");

                    System.out.println("Meu notebook:");
                    myNotebook.exibirInformacoes();

                    System.out.println("Notebook do Professor:");
                    yourNotebook.exibirInformacoes();
                    break;

                case 2:
                    System.out.print("Digite o novo processador: ");
                    String proc = scanner.nextLine();
                    myNotebook.atualizarProcessador(proc);
                    break;

                case 3:
                    System.out.print("Digite o novo armazenamento (ex: 500GB ou 1TB): ");
                    String arm = scanner.nextLine();
                    myNotebook.atualizarArmazenamento(arm);
                    break;

                case 4:
                    System.out.print("Digite o sistema operacional: ");
                    String so = scanner.nextLine();
                    myNotebook.instalarSistemaOperacional(so);
                    break;

                case 5:
                    System.out.println("\nInformações do meu notebook:");
                    myNotebook.exibirInformacoes();
                    break;

                case 0:
                    System.out.println("Encerrando sistema...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        scanner.close();
    }
}
