package projeto_final_bloco_01.model;

public abstract class Livros {
	
	private String nome;
	private String autor;
	private int status;
	
	public Livros(String nome, String autor, int status) {
		this.nome = nome;
		this.autor = autor;
		this.status = status;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}
	
	public void visualizar() {
		
		String status = " ";
		
		switch(this.status) {
			case 1 -> status = "Concluido";
			case 2 -> status = "Não Concluido";
			case 3 -> status = "Em Andamento";
			default -> status = "Desconhecido";
		}
		
		System.out.println("\n=================================");
		System.out.println("Informações Livro");
		System.out.println("===================================");
		System.out.printf("Nome do Livro: %s%n", this.nome);
		System.out.printf("Nome do Autor(a): %s%n", this.autor);
		System.out.printf("Status de Leitura: %d%n", this.status);

	}
	
}
