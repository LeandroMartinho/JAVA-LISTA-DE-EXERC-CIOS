package LeandroMartinho;

import java.util.Scanner;

public class LMFR37 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("************************************************************");
		System.out.println("   Aluno: Leandro Martinho - 0024558                        ");
		System.out.println("   Classe LMFR37 - SOMA ATÉ NÚMERO MÚLTIPLO DE 100          ");
		System.out.println("************************************************************");
		
		
		 int somaTotal = 0, valorDigitado;
	        do {
	            System.out.print("Digite um número: ");
	            Scanner scanner = new Scanner(System.in);
	            valorDigitado = scanner.nextInt();
	            somaTotal += valorDigitado;
	        } while (valorDigitado % 10 != 0);
	        System.out.println("Soma total: " + somaTotal);
	}

}
