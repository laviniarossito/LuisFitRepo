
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


	//Setters
	public void setID(String idPar){
		this.idAt = idPar;
	}

	
}
