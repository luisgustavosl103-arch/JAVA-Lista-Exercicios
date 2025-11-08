package LuisGustavo;

import java.util.Scanner;

public class LGS12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*********************************");
		System.out.println("* Aluno: luis Gustavo - 0025228 ");
		System.out.println("* Classe LGS12 - Tabuada de um número ");
		System.out.println("*********************************");
		Scanner leitor = new Scanner(System.in);

		System.out.println("digite um numero:");
		int numero = leitor.nextInt();

		for (int i = 1; i <= 10; i++) {
			System.out.println(numero + " x " + i + " = " + (numero * i));
		}
leitor.close();
	}

}
