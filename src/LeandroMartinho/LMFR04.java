package LeandroMartinho;

import java.util.Scanner;

public class LMFR04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*****************************************");
		System.out.println("   Aluno: Leandro Martinho - 0024558     ");
		System.out.println("   Classe LMFR04 - PODE VOTAR            ");
		System.out.println("*****************************************");
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Digite sua idade: ");
		int idade = scanner.nextInt();
		if(idade>=18) {
			System.out.println("Pode votar");
		}else {
			System.out.println("Não pode votar");
		}

	}

}
