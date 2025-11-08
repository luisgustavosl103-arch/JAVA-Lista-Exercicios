package LuisGustavo;

import java.util.Scanner;

public class LGS20 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*********************************");
		System.out.println("* Aluno: luis Gustavo - 0025228 ");
		System.out.println("* Classe LGS20 - Números de Fibonacci (n termos)");
		System.out.println("*********************************");
		 Scanner leitor = new Scanner(System.in);

	        System.out.print("Digite quantos termos deseja: ");
	        int n = leitor.nextInt();

	        int a = 0;
	        int b = 1;

	        System.out.println("Sequência de Fibonacci:");

	        for (int i = 1; i <= n; i++) {
	            System.out.println(a);
	            int proximo = a + b;
	            a = b;
	            b = proximo;
	        }

	        leitor.close();
	    }
	}
