package projeto_final_bloco_01;

import java.util.Scanner;

import projeto_final_bloco_01.model.Concluido;
import projeto_final_bloco_01.model.EmAndamento;
import projeto_final_bloco_01.model.NaoConcluido;
import projeto_final_bloco_01.util.Cores;

public class Menu {
	
	private static final Scanner leia = new Scanner(System.in);

	public static void main(String[] args) {
		
		int opcao;
		
		Concluido c1 = new Concluido ("Chocolate quente as quintas-feiras", "Michiko Aoyama", 1, 16);
		c1.visualizar();
		
		NaoConcluido n2 = new NaoConcluido ("Nem todo outono é igual", "Misty Wilson", 2, 5);
		n2.visualizar();

		EmAndamento l3 = new EmAndamento ("Sem controle", "Elsie Silver", 3, 98);
		l3.visualizar();
		
		while(true) {
			System.out.println(Cores.TEXT_PURPLE + Cores.ANSI_BLACK_BACKGROUND
					+ "==================================");
			System.out.println("              BibliOn             ");
			System.out.println("==================================");
			System.out.println("1 - Adicionar Livros              ");
			System.out.println("2 - Listar Todos os Livros        ");
			//System.out.println("3 - Marcar Livro como Concluido   ");
			//System.out.println("4 - Listar Livros Concluidos      ");
			//System.out.println("5 - Atualizar Status de Leitura   ");
			System.out.println("6 - Excluir Livros                ");
			System.out.println("7 - Procurar Livro por Nome       ");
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
				System.out.println(Cores.TEXT_WHITE + "Excluir Livros\n\n");

				keyPress();
				break;
			case 7:
				System.out.println(Cores.TEXT_WHITE + "Procurar Livro por Nome\n\n");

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
		System.out.println("\n=============================================");
		System.out.println("Projeto Desenvolvido por:                    ");
		System.out.println("Maria Julia Medeiros - MariaM@genstudents.org");
		System.out.println("github.com/Maju2016                          ");
		System.out.println("=============================================");
		
	}
	
	public static void keyPress() {
		System.out.println(Cores.TEXT_RESET + "\n\nPressione Enter para continuar...");
		leia.nextLine();
	}
	
	private static void adicionar() {
		
		System.out.println("Digite o nome do livro: ");
		leia.skip("\\R");
		String nome = leia.nextLine();
		
		System.out.println("Digite o nome do autor: ");
		leia.skip("\\R"); 
		String autor = leia.nextLine();
		
		System.out.println("Digite o status de leitura (1 - Concluido | 2 - Não Concluido | 3 - Em Andamento): ");
		int status = leia.nextInt();
		
		/*switch(status) {
		case 1 -> {
			System.out.print("Digite o dia de termino: ");
			int finalizado = leia.nextInt();
			LivrosController.cadastrar(new ContaCorrente(contaController.gerarNumero(), agencia, tipo, titular, saldo, limite));
		}
		case 2 -> {
			System.out.print("Digite o dia do aniversario da conta: ");
			int aniversario = leia.nextInt();
			leia.nextLine();
			contaController.cadastrar(new ContaPoupanca(contaController.gerarNumero(), agencia, tipo, titular, saldo, aniversario));
		}
		default -> System.out.println(Cores.TEXT_RED + "Tipo de conta invalido!" + Cores.TEXT_RESET);
		} */
	}
	
	
	

}
