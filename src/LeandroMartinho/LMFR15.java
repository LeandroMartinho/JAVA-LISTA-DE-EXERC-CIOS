package LeandroMartinho;

import java.util.Scanner;

public class LMFR15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("************************************************************");
		System.out.println("   Aluno: Leandro Martinho - 0024558                        ");
		System.out.println("   Classe LMFR15 - FATORIAL DE UM NÚMERO                    ");
		System.out.println("************************************************************");
		
		
		Scanner scanner = new Scanner(System.in);
		System.out.print("Digite um número para calcular o fatorial: ");
        int n = scanner.nextInt();
        long fatorial = 1;
        for (int i = 1; i <= n; i++) {
            fatorial *= i;
        }
        System.out.println("Fatorial de " + n + " = " + fatorial);
	}

}
