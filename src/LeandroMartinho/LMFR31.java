package LeandroMartinho;

import java.util.Scanner;

public class LMFR31 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("************************************************************");
		System.out.println("   Aluno: Leandro Martinho - 0024558                        ");
		System.out.println("   Classe LMFR31 - CONTAR DE 1 A 10                         ");
		System.out.println("************************************************************");
		
		int a = 1;
        do {
            System.out.println(a);
            a++;
        } while (a <= 10);

        // Exercício 32: Tabuada
        System.out.println("\nExercício 32:");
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
