package LeandroMartinho;

import java.util.Scanner;

public class LMFR38 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("************************************************************");
		System.out.println("   Aluno: Leandro Martinho - 0024558                        ");
		System.out.println("   Classe LMFR38 - CONFIRMAR SAIR COM S                     ");
		System.out.println("************************************************************");
		
		char sair;
        do {
            System.out.print("Deseja sair? (s/n): ");
            Scanner scanner = new Scanner(System.in);
            sair = scanner.next().charAt(0);
        } while (sair != 's' && sair != 'S');
        System.out.println("Saindo...");

	}

}
