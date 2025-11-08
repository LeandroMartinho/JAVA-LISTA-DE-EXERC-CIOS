package LeandroMartinho;

public class LMFR18 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("************************************************************");
		System.out.println("   Aluno: Leandro Martinho - 0024558                        ");
		System.out.println("   Classe LMFR18- MÚLTIPLOS DE 3 ENTRE 1 E 30               ");
		System.out.println("************************************************************");
		
		for (int i = 1; i <= 30; i++) {
            if (i % 3 == 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
	}

}
