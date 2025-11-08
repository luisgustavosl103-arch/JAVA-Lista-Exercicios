package LuisGustavo;

import java.util.Scanner;

public class LGS35 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 System.out.println("*********************************");
	        System.out.println("* Aluno: luis Gustavo - 0025228 ");
	        System.out.println("* Classe LGS35 - Número positivo obrigatório ");
	        System.out.println("*********************************");
	        Scanner leitor = new Scanner(System.in);
	        int numero;

	        do {
	            System.out.print("Digite um número positivo: ");
	            numero = leitor.nextInt();
	        } while (numero <= 0);

	        System.out.println("Número válido: " + numero);

	        leitor.close();
	    }
	}