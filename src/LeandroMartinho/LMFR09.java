package LeandroMartinho;

import java.util.Arrays;
import java.util.Scanner;

public class LMFR09 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*****************************************");
		System.out.println("   Aluno: Leandro Martinho - 0024558     ");
		System.out.println("   Classe LMFR09 - ORDEM CRESCENTE       ");
		System.out.println("*****************************************");
		    
		        Scanner scanner = new Scanner(System.in);

		        int[] numeros = new int[3];

		        System.out.println("Digite o primeiro número: ");
		        numeros[0] = scanner.nextInt();

		        System.out.println("Digite o segundo número: ");
		        numeros[1] = scanner.nextInt();

		        System.out.println("Digite o terceiro número: ");
		        numeros[2] = scanner.nextInt();

		        Arrays.sort(numeros); 

		        System.out.println("Ordem crescente: " + numeros[0] + ", " + numeros[1] + ", " + numeros[2]);

		        scanner.close();
		    
		}

	}


