package LeandroMartinho;

import java.util.Scanner;

public class LMRF27 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("************************************************************");
		System.out.println("   Aluno: Leandro Martinho - 0024558                        ");
		System.out.println("   Classe LMFR27- QUANTIDADE DE NÚMEROS ÍMPARES             ");
		System.out.println("************************************************************");
		
		int impares = 0, contador = 0, valor;
        while (contador < 10) {
            System.out.print("Digite um número: ");
            Scanner scanner = new Scanner(System.in);
            valor = scanner.nextInt();
            if (valor % 2 != 0) impares++;
            contador++;
        }
        System.out.println("Quantidade de ímpares: " + impares);
	}

}
