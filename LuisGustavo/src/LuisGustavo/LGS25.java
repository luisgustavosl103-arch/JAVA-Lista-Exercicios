package LuisGustavo;

import java.util.Scanner;

public class LGS25 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 System.out.println("*********************************");
	        System.out.println("* Aluno: Luis Gustavo - 0025228 ");
	        System.out.println("* Classe LGS25 - Tabuada com while");
	        System.out.println("*********************************");

	        Scanner leitor = new Scanner(System.in);

	        System.out.print("Digite um número: ");
	        int numero = leitor.nextInt();

	        int i = 1;
	        while (i <= 10) {
	            System.out.println(numero + " x " + i + " = " + (numero * i));
	            i++;
	        }

	        leitor.close();
	    }
	
	}


