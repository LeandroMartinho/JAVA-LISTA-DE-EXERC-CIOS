package LeandroMartinho;

import java.util.Scanner;

public class LMFR34 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("************************************************************");
		System.out.println("   Aluno: Leandro Martinho - 0024558                        ");
		System.out.println("   Classe LMFR34- PEDIR SENHA ATÉ ACERTAR                   ");
		System.out.println("************************************************************");
		
		int senhaCorreta;
        do {
            System.out.print("Digite a senha: ");
            Scanner scanner = new Scanner(System.in);
            senhaCorreta = scanner.nextInt();
        } while (senhaCorreta != 1111);
        System.out.println("Acesso liberado!");
	}

}
