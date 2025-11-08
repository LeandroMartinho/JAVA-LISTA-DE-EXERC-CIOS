package LeandroMartinho;

import java.util.Scanner;

public class LMFR26 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("************************************************************");
		System.out.println("   Aluno: Leandro Martinho - 0024558                        ");
		System.out.println("   Classe LMFR26- NÚMERO PRIMO COM WHILE                    ");
		System.out.println("************************************************************");
		
		System.out.print("Digite um número: ");
	    Scanner scanner = new Scanner(System.in);
        int numPrimo = scanner.nextInt();
        int divisor = 2;
        boolean primo = true;
        while (divisor <= numPrimo / 2) {
            if (numPrimo % divisor == 0) {
                primo = false;
                break;
            }
            divisor++;
        }
        if (primo && numPrimo > 1)
            System.out.println(numPrimo + " é primo.");
        else
            System.out.println(numPrimo + " não é primo.");
		
	}

}
