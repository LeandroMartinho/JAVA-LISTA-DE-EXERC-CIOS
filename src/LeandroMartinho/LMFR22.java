package LeandroMartinho;

import java.util.Scanner;

public class LMFR22 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("************************************************************");
		System.out.println("   Aluno: Leandro Martinho - 0024558                        ");
		System.out.println("   Classe LMFR22- SOMA DE DOIS NÚMEROS ATÉ DIGITAR 0        ");
		System.out.println("************************************************************");
		
		int num, soma = 0;
        do {
        	Scanner scanner = new Scanner(System.in);
            System.out.print("Digite um número (0 para parar): ");
            num = scanner.nextInt();
            soma += num;
        } while (num != 0);
        System.out.println("Soma total: " + soma);
	}

}
