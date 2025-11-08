package LuisGustavo;

import java.util.Scanner;

public class LGS06 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*********************************");
		System.out.println("* Aluno: luis Gustavo - 0025228 ");
		System.out.println("* Classe LGS06 - Mútiplo de 3 e ou 5 ");
		System.out.println("*********************************");
		
		Scanner leitor = new Scanner(System.in);
		
		System.out.println("Digite um número para saber se é mútiplo de 3 e ou 5:");
		
		int num = leitor.nextInt();
		
		if (num % 3 == 0 && num % 5 == 0 ) {
			System.out.println("O seu numero é multiplo de 3 e 5 ");
		}else if (num % 3 == 0) {
			System.out.println("O seu número é multiplo de 3 ");
		}
		else if (num % 5 == 0) {
			System.out.println("O seu número é multiplo de 5 ");
		}
		else {
			System.out.println("O seu número nao é multiplo de 3 e nem de 5");
		}
		leitor.close();
	}

}
