package LeandroMartinho;

import java.util.Scanner;

public class LMFR05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*****************************************");
		System.out.println("   Aluno: Leandro Martinho - 0024558     ");
		System.out.println("   Classe LMFR05- NOTAS E APROVAÇÃO     ");
		System.out.println("*****************************************");
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Digite a nota do primeiro bimestre: ");
		int nota1 = scanner.nextInt();
		System.out.println("Digite a nota do segundo bimestre: ");
		int nota2 = scanner.nextInt();
		System.out.println("Digite a nota do terceiro bimestre: ");
		int nota3 = scanner.nextInt();
		System.out.println("Digite a nota do quarto bimestre: ");
		int nota4 = scanner.nextInt();
		
		float soma = nota1+nota2+nota3+nota4;
		float media = soma /4;
		
		if(media < 6) {
			System.out.println("Aluno reprovado");
		}else {
			System.out.println("Aluno aprovado");
		}

	}

}
