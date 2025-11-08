package LeandroMartinho;

import java.util.Scanner;

public class LMFR30 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("************************************************************");
		System.out.println("   Aluno: Leandro Martinho - 0024558                        ");
		System.out.println("   Classe LMFR30 - MENU ATÉ ESCOLHER SAIR                   ");
		System.out.println("************************************************************");
		
		 int opcao = 0;
	        while (opcao != 3) {
	            Scanner scanner = new Scanner(System.in);
	            System.out.println("1 - Olá\n2 - Tudo bem?\n3 - Sair");
	            System.out.print("Escolha: ");
	            opcao = scanner.nextInt();
	        }

	}

}
