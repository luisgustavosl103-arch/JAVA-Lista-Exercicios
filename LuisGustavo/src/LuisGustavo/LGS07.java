package LuisGustavo;

import java.util.Scanner;

public class LGS07 {

	public static void main(String[] args) {

		Scanner leitor = new Scanner(System.in);

		System.out.println("*********************************");
		System.out.println("* Aluno: luis Gustavo - 0025228 ");
		System.out.println("* Classe LGS07 - Triângulo válido ");
		System.out.println("*********************************");

		System.out.println("Digite o comprimento dos 3 lados do trângulo, e descubra se é válido ou nao");
		System.out.print("Digite o comprimento do Lado A: ");
		double ladoA = leitor.nextDouble();
		System.out.print("Digite o comprimento do Lado B: ");
		double ladoB = leitor.nextDouble();
		System.out.print("Digite o comprimento do Lado C: ");
		double ladoC = leitor.nextDouble();

		if (ladoA <= 0 || ladoB <= 0 || ladoC <= 0) {
			System.out.println(" Os lados não podem ser zero ou negativos.");
		} else if ((ladoA < (ladoB + ladoC)) && (ladoB < (ladoA + ladoC)) && (ladoC < (ladoA + ladoB))) {
			System.out.println("Os lados " + ladoA + ", " + ladoB + ", " + ladoC + " formam um triângulo válido.");
		} else {
			System.out.println("Os lados " + ladoA + ", " + ladoB + ", " + ladoC + " não formam um triângulo válido.");
		}
		leitor.close();
	}
}