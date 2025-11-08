package LuisGustavo;

import java.util.Scanner;

public class LGS01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*********************************");
		System.out.println("* Aluno: luis Gustavo - 0025228 ");
		System.out.println("* Classe LGS01 - Número Positivo ou negativo");
		System.out.println("*********************************");
		
		Scanner leitor = new Scanner(System.in);
		
		System.out.println("Digite um número para saber se é negativo ou positivo:");
		
		int num = leitor.nextInt();

		if (num > 0) {
			System.out.println("o número " + num + " é positivo");
		} else {
			System.out.println("o número " + num + " é negativo");
		}
		leitor.close();

	}

}
