
public class Treinador extends Pessoa {

	String especialidadeAt;
	
	public Treinador(int idPar, String nomePar, int idadePar, String especialidadePar){
		super(idPar, nomePar, idadePar);
		this.especialidadeAt = especialidadePar;
	}
	
	public String getEspecialidade() {
		return especialidadeAt;
	}
	
	public void setEspecialidade(String especialidadePar){
		this.especialidadeAt = especialidadePar;
	}
	
}
