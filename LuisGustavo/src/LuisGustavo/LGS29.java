package LuisGustavo;

import java.util.Scanner;

public class LGS29 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 System.out.println("*********************************");
	        System.out.println("* Aluno: Luis Gustavo - 0025228 ");
	        System.out.println("* Classe LGS29 - Contar dígitos de um número");
	        System.out.println("*********************************");

	        Scanner leitor = new Scanner(System.in);

	        System.out.print("Digite um número positivo: ");
	        int numero = leitor.nextInt();

	        int qtd = 0;

	        while (numero > 0) {
	            numero = numero / 10;
	            qtd++;
	        }

	        System.out.println("Quantidade de dígitos: " + qtd);
	        leitor.close();
	    }
	}