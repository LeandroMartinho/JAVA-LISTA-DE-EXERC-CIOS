package LeandroMartinho;

import java.util.Scanner;

public class LMFR40 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("************************************************************");
		System.out.println("   Aluno: Leandro Martinho - 0024558                        ");
		System.out.println("   Classe LMFR40 - Maior número até digitar negativo        ");
		System.out.println("************************************************************");
		  int maior = Integer.MIN_VALUE;
	        int entrada;
	        Scanner scanner = new Scanner(System.in);
	        do {
	            System.out.print("Digite um número (negativo para parar): ");
	            entrada = scanner.nextInt();
	            if (entrada > maior && entrada >= 0)
	                maior = entrada;
	        } while (entrada >= 0);
	        System.out.println("Maior número digitado: " + maior);

	        scanner.close();
	    }
	
	}

