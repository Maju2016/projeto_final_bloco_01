package projeto_final_bloco_01.repository;

import projeto_final_bloco_01.model.Livros;

public interface LivrosRepository {
	
	//Metodos do CRUD
	
	public void adicionar(Livros livros);
	public void listarTodas();
	public void atualizar(int status);
	public void procurarPorNome(String nome);
	public void deletar(String nome);
	public void listarConcluido(int status);

	
}
