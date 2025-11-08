package LeandroMartinho;

import java.util.Scanner;

public class LMFR35 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("************************************************************");
		System.out.println("   Aluno: Leandro Martinho - 0024558                        ");
		System.out.println("   Classe LMFR35- NÚMERO POSITIVO OBRIGATÓRIO               ");
		System.out.println("************************************************************");
		 int positivo;
	        do {
	            System.out.print("Digite um número positivo: ");
	            Scanner scanner = new Scanner(System.in);
	            positivo = scanner.nextInt();
	        } while (positivo <= 0);
	        System.out.println("Número válido: " + positivo);
	}

}
