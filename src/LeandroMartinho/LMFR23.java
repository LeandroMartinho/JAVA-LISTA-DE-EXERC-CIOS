package LeandroMartinho;

import java.util.Scanner;

public class LMFR23 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("************************************************************");
		System.out.println("   Aluno: Leandro Martinho - 0024558                        ");
		System.out.println("   Classe LMFR23- SENHA CORRETA                             ");
		System.out.println("************************************************************");
		
		 int senha = 0;
	        while (senha != 1234) {
	        	Scanner scanner = new Scanner(System.in);
	            System.out.print("Digite a senha: ");
	            senha = scanner.nextInt();
	        }
	        System.out.println("Senha correta! Acesso liberado.");


	}

}
