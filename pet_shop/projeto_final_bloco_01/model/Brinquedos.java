package projeto_final_bloco_01.model;

public class Brinquedos extends Produto{
	

	private String tipoAnimal;

	public Brinquedos(int id, String nome, int categoria, float preco, String tipoAnimal) {
		super(id, nome, categoria, preco);
		this.tipoAnimal = tipoAnimal;
	}

	public String gettipoAnimal() {
		return tipoAnimal;
	}

	public void settipoAnimal(String tipoAnimal) {
		this.tipoAnimal = tipoAnimal;
	}
	
	public void visualizar() {
		super.visualizar();
		System.out.printf("Brinquedo para:: %s\n", this.tipoAnimal);
	}
}
