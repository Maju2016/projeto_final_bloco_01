package projeto_final_bloco_01.model;

public class NaoConcluido extends Livros{
	
	private int parado;

	public NaoConcluido(String nome, String autor, int status, int parado) {
		super(nome, autor, status);
		this.parado = parado;
	}

	public int getParado() {
		return parado;
	}

	public void setParado(int parado) {
		this.parado = parado;
	}
	
	public void visualizar() {
		super.visualizar();
		System.out.printf("\nStatus de leitura: %d", this.parado);
	}

}
