package LeandroMartinho;

import java.util.Scanner;

public class LMFR07 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*****************************************");
		System.out.println("   Aluno: Leandro Martinho - 0024558     ");
		System.out.println("   Classe LMFR07 - TRIÂNGULO VÁLIDO      ");
		System.out.println("*****************************************");
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Digite quantos lados o triângulo possui: ");
		double lados = scanner.nextDouble();
		if(lados !=3) {
			System.out.println("Esse triângulo não é válido");
		}else {
			System.out.println("Triângulo válido");
		}
	}

}
