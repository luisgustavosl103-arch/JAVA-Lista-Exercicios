package LuisGustavo;

import java.util.Scanner;

public class LGS34 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 System.out.println("*********************************");
	        System.out.println("* Aluno: luis Gustavo - 0025228 ");
	        System.out.println("* Classe LGS34 - Pedir senha até acertar ");
	        System.out.println("*********************************");

	        Scanner leitor = new Scanner(System.in);
	        int senha;

	        do {
	            System.out.print("Digite a senha: ");
	            senha = leitor.nextInt();
	        } while (senha != 1111);

	        System.out.println("Acesso liberado!");

	        leitor.close();
	}
}