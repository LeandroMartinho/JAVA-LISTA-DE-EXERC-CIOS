package LeandroMartinho;

import java.util.Scanner;

public class LMFR02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*****************************************");
		System.out.println("   Aluno: Leandro Martinho - 0024558     ");
		System.out.println("   Classe LMFR02 - PAR E ÍMPAR           ");
		System.out.println("*****************************************");
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Digite um número: ");
		int numero = scanner.nextInt();
		if(numero %2 == 0) {
			System.out.println("Número é par");
		}else {
			System.out.println("Número é ímpar");
		}

}
}
		

	