package LuisGustavo;

import java.util.Scanner;

public class LGS32 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 System.out.println("*********************************");
	        System.out.println("* Aluno: luis Gustavo - 0025228 ");
	        System.out.println("* Classe LGS32 - Tabuada de um número ");
	        System.out.println("*********************************");

	        Scanner leitor = new Scanner(System.in);

	        System.out.print("Digite um número: ");
	        int numero = leitor.nextInt();

	        int i = 1;

	        do {
	            System.out.println(numero + " x " + i + " = " + (numero * i));
	            i++;
	        } while (i <= 10);

	        leitor.close();
	    }
	}
