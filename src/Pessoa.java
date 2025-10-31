
public class Pessoa {

	int idAt;
	String nomeAt;
	int idadeAt;
		
	public Pessoa(){
		
	}
	
	public Pessoa(int idPar, String nomePar, int idadePar){
		this.idAt = idPar;
		this.nomeAt = nomePar;
		this.idadeAt = idadePar;
	}
	
	public int getID(){
		return idAt;
	}
	
	public String getNome(){
		return nomeAt;
	}
	
	public int getIdade(){
		return idadeAt;
	}

	public void setID(int idPar){
		this.idAt = idPar;
	}
	
	public void setNome(String nomePar){
		this.nomeAt = nomePar;
	}

	public void setIdade(int idadePar){
		this.idadeAt = idadePar;
	}

	public void mostrarInformacoes() {
		System.out.println(idAt);
		System.out.println(nomeAt);
		System.out.println(idadeAt);
	}

	
}
