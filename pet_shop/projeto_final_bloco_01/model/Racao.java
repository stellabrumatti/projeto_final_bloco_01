package projeto_final_bloco_01.model;

public class Racao extends Produto {
private String marca;
	
	public Racao(int id, String nome, int categoria, float preco, String marca) {
		super(id, nome, categoria, preco);
		this.marca = marca;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public void visualizar() {
		super.visualizar();
		System.out.printf("Marca da ração: %s%n", this.marca);
	}
	

}
