package LeandroMartinho;

public class LMFR28 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("************************************************************");
		System.out.println("   Aluno: Leandro Martinho - 0024558                        ");
		System.out.println("   Classe LMFR28- SOMA DOS PARES ENTRE 1 E 100              ");
		System.out.println("************************************************************");
		
		 int somaPares = 0, x = 1;
	        while (x <= 100) {
	            if (x % 2 == 0) somaPares += x;
	            x++;
	        }
	        System.out.println("Soma dos pares: " + somaPares);
	}

}
