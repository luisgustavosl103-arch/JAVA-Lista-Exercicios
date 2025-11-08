package LuisGustavo;

import java.util.Scanner;

public class LGS38 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 System.out.println("*********************************");
	        System.out.println("* Aluno: luis Gustavo - 0025228 ");
	        System.out.println("* Classe LGS38 - Confirmar saída com 's'");
	        System.out.println("*********************************");

	        Scanner leitor = new Scanner(System.in);

	        char opcao;

	        do {
	            System.out.println("Deseja sair? (s/n)");
	            opcao = leitor.next().toLowerCase().charAt(0);

	        } while (opcao != 's');

	        System.out.println("Programa encerrado.");

	        leitor.close();
	    }
	}
