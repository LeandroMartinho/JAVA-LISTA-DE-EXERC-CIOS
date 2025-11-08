package LeandroMartinho;

import java.util.Scanner;

public class LMFR19 {

	public static void main(String[] args) {
		// TODO Auto-generated method 
		System.out.println("************************************************************");
		System.out.println("   Aluno: Leandro Martinho - 0024558                        ");
		System.out.println("   Classe LMFR19- verificar se um número é primo            ");
		System.out.println("************************************************************");
		
		
		Scanner scanner= new Scanner(System.in);
		System.out.print("Digite um número: ");
        int numero = scanner.nextInt();
        boolean primo = true;
        if (numero <= 1) {
            primo = false;
        } else {
            for (int i = 2; i <= numero / 2; i++) {
                if (numero % i == 0) {
                    primo = false;
                    break;
                }
            }
        }
        if (primo) {
            System.out.println(numero + " é primo.");
        } else {
            System.out.println(numero + " não é primo.");
        }
	}

}
