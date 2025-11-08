package LeandroMartinho;

import java.util.Scanner;

public class LMFR29 {

	public static void main(String[] args) {
		
		System.out.println("************************************************************");
		System.out.println("   Aluno: Leandro Martinho - 0024558                        ");
		System.out.println("   Classe LMFR29- CONTAR OS DÍGITOS DE UM NÚME              ");
		System.out.println("************************************************************");
		// TODO Auto-generated method stub
		
		System.out.print("Digite um número: ");
		Scanner scanner = new Scanner(System.in);
        int num2 = scanner.nextInt();
        int digitos = 0;
        while (num2 > 0) {
            num2 /= 10;
            digitos++;
        }
        System.out.println("Quantidade de dígitos: " + digitos);

	}

}
