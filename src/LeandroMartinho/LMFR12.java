package LeandroMartinho;

import java.util.Scanner;

public class LMFR12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*****************************************");
		System.out.println("   Aluno: Leandro Martinho - 0024558     ");
		System.out.println("   Classe LMFR12 - TABUADA DE UM NÚMERO  ");
		System.out.println("*****************************************");
		
		Scanner scanner = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int num = scanner.nextInt();
        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " x " + i + " = " + (num * i));
        }
        }

	}


