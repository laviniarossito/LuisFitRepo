import java.util.ArrayList;
import java.util.Scanner;

public class ClassePrincipal {

	public static void main(String[] args) {

		Atleta obat_1 = new Atleta(1, "Mikael", 17, "Futebol");
		Atleta obat_2 = new Atleta(2, "Letícia", 17, "Hipismo");
		
		obat_1.mostrarInformacoes();
		obat_2.mostrarInformacoes();
		
		Scanner sc = new Scanner(System.in);
		ArrayList<Atleta> atleta_var = new ArrayList<>();
	}

}
