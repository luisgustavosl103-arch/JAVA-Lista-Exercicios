package LuisGustavo;

import java.util.Scanner;

public class LGS30 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  System.out.println("*********************************");
	        System.out.println("* Aluno: Luis Gustavo - 0025228 ");
	        System.out.println("* Classe LGS30 - Menu até escolher sair");
	        System.out.println("*********************************");

	        Scanner leitor = new Scanner(System.in);
	        int opcao = 0;

	        while (opcao != 4) {
	            System.out.println("\n======= MENU =======");
	            System.out.println("1 - Tabuada");
	            System.out.println("2 - Verificar se um número é par ou ímpar");
	            System.out.println("3 - Somar dois números");
	            System.out.println("4 - Sair");
	            System.out.print("Escolha uma opção: ");
	            opcao = leitor.nextInt();

	            if (opcao == 1) {
	                System.out.print("Digite um número: ");
	                int num = leitor.nextInt();
	                for (int i = 1; i <= 10; i++) {
	                    System.out.println(num + " x " + i + " = " + (num * i));
	                }

	            } else if (opcao == 2) {
	                System.out.print("Digite um número: ");
	                int num = leitor.nextInt();
	                if (num % 2 == 0) {
	                    System.out.println("O número é PAR");
	                } else {
	                    System.out.println("O número é ÍMPAR");
	                }

	            } else if (opcao == 3) {
	                System.out.print("Digite o primeiro número: ");
	                int n1 = leitor.nextInt();
	                System.out.print("Digite o segundo número: ");
	                int n2 = leitor.nextInt();
	                System.out.println("Soma = " + (n1 + n2));

	            } else if (opcao == 4) {
	                System.out.println("Encerrando o programa...");

	            } else {
	                System.out.println("Opção inválida, tente novamente.");
	            }
	        }

	        leitor.close();
	    }
	}
