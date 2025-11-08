package LeandroMartinho;

import java.util.Scanner;

public class LMFR25 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("************************************************************");
		System.out.println("   Aluno: Leandro Martinho - 0024558                        ");
		System.out.println("   Classe LMFR25- TABUADA COM WHILE                         ");
		System.out.println("************************************************************");
		
		System.out.print("Digite um número: ");
		Scanner scanner = new Scanner(System.in);
        int numero = scanner.nextInt();
        int cont = 1;
        while (cont <= 10) {
            System.out.println(numero + " x " + cont + " = " + (numero * cont));
            cont++;
        }

	}

}
