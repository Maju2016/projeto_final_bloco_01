package projeto_final_bloco_01.model;

public class Concluido extends Livros{
	
	private int finalizado;

	public Concluido(String nome, String autor, int status, int finalizado) {
		super(nome, autor, status);
	}

	public int getFinalizado() {
		return finalizado;
	}

	public void setFinalizado(int finalizado) {
		this.finalizado = finalizado;
	}

	public void visualizar() {
		super.visualizar();
		System.out.printf("Nota: %d", this.finalizado);
	}
	
	
	
}
