package projeto_final_bloco_01;

import java.util.Scanner;
import projeto_final_bloco_01.util.Cores;

public class Menu {
	
	private static final Scanner leia = new Scanner(System.in);

	public static void main(String[] args) {
		
		int opcao;
		
		while(true) {
			System.out.println(Cores.TEXT_PURPLE + Cores.ANSI_BLACK_BACKGROUND
					+ "==================================");
			System.out.println("              BibliOn             ");
			System.out.println("==================================");
			System.out.println("1 - Adicionar Livros              ");
			System.out.println("2 - Listar Todos os Livros        ");
			System.out.println("3 - Marcar Livro como Concluido   ");
			System.out.println("4 - Listar Livros Concluidos      ");
			System.out.println("5 - Atualizar Status de Leitura   ");
			System.out.println("6 - Adicionar a Lista de Desejos  ");
			System.out.println("7 - Lista de Desejos              ");
			System.out.println("8 - Excluir Livros                ");
			System.out.println("0 - Sair                          ");
			System.out.println("==================================");
			System.out.println("Digite a opcao desejada:          ");			
			System.out.println("==================================");

			
			opcao = leia.nextInt();
			
			if(opcao == 0) {
				System.out.println("\n BibliOn - Sua Estante dos Sonhos na Palma da Mao!");
				sobre();
				leia.close();
				System.exit(0);
			}
			switch (opcao) {
			case 1:
				System.out.println(Cores.TEXT_WHITE + "Adicionar Livros\n\n");

				keyPress();
				break;
			case 2:
				System.out.println(Cores.TEXT_WHITE + "Listar Todos os Livros\n\n");

				keyPress();
				break;
			case 3:
				System.out.println(Cores.TEXT_WHITE + "Marcar Livro como Concluido\n\n");

				keyPress();
				break;
			case 4:
				System.out.println(Cores.TEXT_WHITE + "Listar Livros Concluidos\n\n");

				keyPress();
				break;
			case 5:
				System.out.println(Cores.TEXT_WHITE + "Atualizar Status de Leitura\n\n");

				keyPress();
				break;
			case 6:
				System.out.println(Cores.TEXT_WHITE + "Adicionar a Lista de Desejos\n\n");

				keyPress();
				break;
			case 7:
				System.out.println(Cores.TEXT_WHITE + "Lista de Desejos\n\n");

				keyPress();
				break;
			case 8:
				System.out.println(Cores.TEXT_WHITE + "Excluir Livros\n\n");

				keyPress();
				break;
			default:
				System.out.println(Cores.TEXT_RED_BOLD + "\nOpção Inválida!\n" + Cores.TEXT_RESET);
				
				keyPress();
				break;
			}
		}
	}

	public static void sobre() {
		System.out.println("\n============================================");
		System.out.println("Projeto Desenvolvido por:                    ");
		System.out.println("Maria Julia Medeiros - MariaM@genstudents.org");
		System.out.println("github.com/Maju2016                          ");
		System.out.println("=============================================");
		
	}
	
	public static void keyPress() {
		System.out.println(Cores.TEXT_RESET + "\n\nPressione Enter para continuar...");
		leia.nextLine();
	}

}
