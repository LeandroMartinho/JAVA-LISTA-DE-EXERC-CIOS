package LeandroMartinho;

import java.util.Scanner;

public class LMFR20 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("************************************************************");
		System.out.println("   Aluno: Leandro Martinho - 0024558                        ");
		System.out.println("   Classe LMFR19- SEQUÊNCIA DE FIBONACCI                    ");
		System.out.println("************************************************************");
		
		Scanner scanner = new Scanner(System.in);
		System.out.print("Digite o número de termos: ");
        int termos = scanner.nextInt();
        int a = 0, b = 1, c;
        System.out.print("Sequência: ");
        for (int i = 1; i <= termos; i++) {
            System.out.print(a + " ");
            c = a + b;
            a = b;
            b = c;
        }

        scanner.close();
    }
	

}
