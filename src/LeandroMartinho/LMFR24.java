package LeandroMartinho;

import java.util.Scanner;

public class LMFR24 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("************************************************************");
		System.out.println("   Aluno: Leandro Martinho - 0024558                        ");
		System.out.println("   Classe LMFR24- VERIFICAR SE UM NÚMERO É POSITIVO         ");
		System.out.println("************************************************************");
		
		int n;
        do {
        	Scanner scanner = new Scanner(System.in);
            System.out.print("Digite um número positivo: ");
            n = scanner.nextInt();
        } while (n <= 0);
        System.out.println("Número positivo digitado: " + n);

	}

}
