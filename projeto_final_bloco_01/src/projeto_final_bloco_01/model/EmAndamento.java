package projeto_final_bloco_01.model;

public class EmAndamento extends Livros{
	
	private int lendo;

	public EmAndamento(String nome, String autor, int status, int lendo) {
		super(nome, autor, status);
		this.lendo = lendo;
	}

	public int getLendo() {
		return lendo;
	}

	public void setLendo(int lendo) {
		this.lendo = lendo;
	}
	
	public void visualizar() {
		super.visualizar();
		System.out.printf("\nPágina atual: %d", this.lendo);
	}

}
