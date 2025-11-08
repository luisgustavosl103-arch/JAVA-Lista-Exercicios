package LuisGustavo;

import java.util.Scanner;

public class LGS04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*********************************");
		System.out.println("* Aluno: luis Gustavo - 0025228 ");
		System.out.println("* Classe LGS04 - Pode votar? ");
		System.out.println("*********************************");

		Scanner leitor = new Scanner(System.in);

		System.out.println("Digite sua idade e saiba se pode votar ou não: ");

		int idade = leitor.nextInt();

		if (idade >= 16) {
			System.out.println("Pode votar");
		} else {
			System.out.println("Não pode votar");
		}
		leitor.close();

	}

}
