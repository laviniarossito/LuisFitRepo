
public class Atleta extends Pessoa {

	String modalidadeAt;
	
	public Atleta(int idPar, String nomePar, int idadePar, String modalidadePar){
		super(idPar, nomePar, idadePar);
		this.modalidadeAt = modalidadePar;
	}
	
	public String getModalidade() {
		return modalidadeAt;
	}
	
	public void setModalidade(String modalidadePar){
		this.modalidadeAt = modalidadePar;
	}
	
	@Override
	public void mostrarInformacoes() {
		System.out.println("Dados do Atleta");
		super.mostrarInformacoes();
		System.out.println( "- - - - - - - ");
	}
	
}
