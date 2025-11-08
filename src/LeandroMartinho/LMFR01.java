package LeandroMartinho;

import java.util.Scanner;

public class LMFR01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*****************************************");
		System.out.println("   Aluno: Leandro Martinho - 0024558     ");
		System.out.println("   Classe LMFR01 - POSITIVO E NAGATIVO   ");
		System.out.println("*****************************************");
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Digite um número: ");
		int numero = scanner.nextInt();
		if(numero >0) {
			System.out.println("Número é positivo");
		}else {
			System.out.println("Número é negativo");
		}

}
}