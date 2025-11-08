package LuisGustavo;

import java.util.Scanner;

public class LGS37 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		   System.out.println("*********************************");
	        System.out.println("* Aluno: luis Gustavo - 0025228 ");
	        System.out.println("* Classe LGS37 - Soma até múltiplo de 10");
	        System.out.println("*********************************");

	        Scanner leitor = new Scanner(System.in);

	        int numero;
	        int soma = 0;

	        do {
	            System.out.print("Digite um número: ");
	            numero = leitor.nextInt();
	            soma += numero;
	        } while (numero % 10 != 0);

	        System.out.println("Soma total = " + soma);

	        leitor.close();
	    }
	}