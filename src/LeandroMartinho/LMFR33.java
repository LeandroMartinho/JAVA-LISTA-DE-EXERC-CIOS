package LeandroMartinho;

import java.util.Scanner;

public class LMFR33 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("************************************************************");
		System.out.println("   Aluno: Leandro Martinho - 0024558                        ");
		System.out.println("   Classe LMFR33- MENU COM OPÇÃO DE SAIR                    ");
		System.out.println("************************************************************");
		
		
		 int escolha;
		 Scanner scanner = new Scanner(System.in);
	        do {
	            System.out.println("1 - Mensagem\n2 - Sair");
	            escolha = scanner.nextInt();
	            if (escolha == 1) System.out.println("Você escolheu a mensagem!");
	        } while (escolha != 2);
	}

}
