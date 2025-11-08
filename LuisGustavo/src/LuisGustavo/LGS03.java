package LuisGustavo;

import java.util.Scanner;

public class LGS03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*********************************");
		System.out.println("* Aluno: luis Gustavo - 0025228 ");
		System.out.println("* Classe LGS03 - Maior de dois números");
		System.out.println("*********************************");

		Scanner leitor = new Scanner(System.in);

		System.out.println("Digite 2 numeros e descubra qual maior:");

		int num1 = leitor.nextInt();
		int num2 = leitor.nextInt();

		if (num1 > num2) {
			System.out.println("O primeiro número é maior que o segundo");
		} else if (num1 == num2) {
			System.out.println("os números são iguais");
		} else {
			System.out.println("O segundo número é maior que o primeiro");
		}
		leitor.close();
	}

}
