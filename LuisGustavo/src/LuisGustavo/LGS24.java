package LuisGustavo;

import java.util.Scanner;

public class LGS24 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 System.out.println("*********************************");
	        System.out.println("* Aluno: Luis Gustavo - 0025228 ");
	        System.out.println("* Classe LGS24 - Número positivo ");
	        System.out.println("*********************************");

	        Scanner leitor = new Scanner(System.in);
	        int numero = -1;

	        while (numero <= 0) {
	            System.out.print("Digite um número positivo: ");
	            numero = leitor.nextInt();
	        }

	        System.out.println("Número positivo digitado: " + numero);
	        leitor.close();
	    }
	}


