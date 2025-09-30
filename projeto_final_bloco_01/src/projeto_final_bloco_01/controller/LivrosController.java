package projeto_final_bloco_01.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import projeto_final_bloco_01.model.Livros;
import projeto_final_bloco_01.repository.LivrosRepository;

public class LivrosController implements LivrosRepository {

	private List<Livros> listaContas = new ArrayList<Livros>();
	int numero = 0;
	
	@Override
	public void listarTodas() {
		for(var livro : listaContas) {
			livro.visualizar();
		}
		
	}

	@Override
	public void adicionar(Livros livro) {
		listaContas.add(livro);
		System.out.println("\n✨Livro Adicionado com sucesso!");
	}

/*	@Override
	public void atualizar(Conta conta) {

		var buscarConta = buscarCollection(conta.getNumero());
		
		if(buscarConta != null) {
			listaContas.set(listaContas.indexOf(buscarConta), conta);
			System.out.printf("|nA conta numero: %d foi atualizada com sucesso!%n", conta.getNumero());
		}
		else {
			System.out.printf("A Conta número: %d não foi encontrada!%n", conta.getNumero());
		}
		
	} */

	@Override
	public void deletar(String nome) {

		var conta = buscarCollection(numero);
		
		if(conta != null) {
			if(listaContas.remove(conta) == true) {
				System.out.printf("\nA conta numero %d foi deletada com sucesso!%n", numero);
			}
		}
		else {
			System.out.printf("A Conta número: %d não foi encontrada!%n", numero);
		}
		
	}

	
	
	@Override
	public void procurarPorNome(String nome) {

		List<Livros> listaTitulares = listaContas.stream()
				.filter(c -> c.getTitular().toUpperCase().contains(titular.toUpperCase()))
				.collect(Collectors.toList());
		
		if(listaTitulares.isEmpty()) {
			System.out.printf("\nNenhuma conta foi encontrada para titulares que possuam o nome: %s", titular);
		}
		
		for(var conta : listaTitulares) {
			conta.visualizar();
		}
		
	}

	
}