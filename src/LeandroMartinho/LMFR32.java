package LeandroMartinho;

import java.util.Scanner;

public class LMFR32 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("************************************************************");
		System.out.println("   Aluno: Leandro Martinho - 0024558                        ");
		System.out.println("   Classe LMFR32 - TABUADA                                  ");
		System.out.println("************************************************************");
		
		 System.out.print("Digite um número: ");
		 Scanner scanner = new Scanner(System.in);
	        int nTabuada = scanner.nextInt();
	        int t = 1;
	        do {
	            System.out.println(nTabuada + " x " + t + " = " + (nTabuada * t));
	            t++;
	        } while (t <= 10);
	}

}
