package LuisGustavo;

import java.util.Scanner;

public class LGS23 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*********************************");
		System.out.println("* Aluno: luis Gustavo - 0025228 ");
		System.out.println("* Classe LGS23 - Senha correta ");
		System.out.println("*********************************");
		Scanner leitor = new Scanner(System.in);
		 final String senhaCorreta = "0025228";
	        String senhaDigitada = "";

	        while (!senhaDigitada.equals(senhaCorreta)) {
	            System.out.print("Digite a senha: ");
	            senhaDigitada = leitor.nextLine();

	            if (!senhaDigitada.equals(senhaCorreta)) {
	                System.out.println("Senha incorreta. Tente novamente.");
	            }
	        }

	        System.out.println("Acesso permitido!");

	        leitor.close();
	    }
	}