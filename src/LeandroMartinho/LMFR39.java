package LeandroMartinho;

import java.util.Scanner;

public class LMFR39 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("************************************************************");
		System.out.println("   Aluno: Leandro Martinho - 0024558                        ");
		System.out.println("   Classe LMFR39 - VALIDAR NÚMERO ENTE 1 E 5                ");
		System.out.println("************************************************************");
		
		
		  System.out.println("\nExercício 39:");
	        int numeroValidado;
	        Scanner scanner = new Scanner(System.in);
	        do {
	            System.out.print("Digite um número entre 1 e 5: ");
	            numeroValidado = scanner.nextInt();
	            
	        } while (numeroValidado < 1 || numeroValidado > 5);
	        System.out.println("Número válido: " + numeroValidado);

	}

}
