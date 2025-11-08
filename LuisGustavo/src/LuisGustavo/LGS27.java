package LuisGustavo;

import java.util.Scanner;

public class LGS27 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 System.out.println("*********************************");
	        System.out.println("* Aluno: Luis Gustavo - 0025228 ");
	        System.out.println("* Classe LGS27 - Quantidade de números ímpares digitados ");
	        System.out.println("*********************************");

	        Scanner leitor = new Scanner(System.in);

	        int contador = 1;
	        int impares = 0;

	        while (contador <= 10) {
	            System.out.print("Digite um número: ");
	            int num = leitor.nextInt();

	            if (num % 2 != 0) {
	                impares++;
	            }

	            contador++;
	        }

	        System.out.println("Você digitou " + impares + " números ímpares.");
	        leitor.close();
	    }
	}
