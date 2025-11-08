package LeandroMartinho;

import java.util.Scanner;

public class LMFR06 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*****************************************");
		System.out.println("   Aluno: Leandro Martinho - 0024558     ");
		System.out.println("   Classe LMFR06 - MULTIPLO DE 3 E/OU 5  ");
		System.out.println("*****************************************");
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Digite um número: ");
		int numero = scanner.nextInt();
		if (numero %3 == 0 || numero %5==0) {
		System.out.println("Número múltiplo de 3 e/ou 5");
	} else {
		System.out.println("Número não é múltiplo de 3 e/ou 5");
	}

}
}