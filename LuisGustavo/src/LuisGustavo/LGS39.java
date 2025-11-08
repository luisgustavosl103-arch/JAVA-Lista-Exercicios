package LuisGustavo;

import java.util.Scanner;

public class LGS39 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	      System.out.println("*********************************");
	        System.out.println("* Aluno: luis Gustavo - 0025228 ");
	        System.out.println("* Classe LGS39 - Validar número entre 1 e 5");
	        System.out.println("*********************************");

	        Scanner leitor = new Scanner(System.in);
	        int numero;

	        do {
	            System.out.print("Digite um número entre 1 e 5: ");
	            numero = leitor.nextInt();
	        } while (numero < 1 || numero > 5);

	        System.out.println("Número válido: " + numero);

	        leitor.close();
	    }
	}
