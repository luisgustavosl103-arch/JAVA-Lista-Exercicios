package LuisGustavo;

import java.util.Scanner;

public class LGS22 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*********************************");
		System.out.println("* Aluno: luis Gustavo - 0025228 ");
		System.out.println("* Classe LGS22 - Soma de números até digitar zero ");
		System.out.println("*********************************");
		Scanner leitor = new Scanner(System.in);

        int numero;
        int soma = 0;

        System.out.println("Digite números para somar. Digite 0 para parar.");

        while (true) {
            numero = leitor.nextInt();

            if (numero == 0) {
                break; 
            }

            soma += numero;
        }

        System.out.println("A soma total é: " + soma);

        leitor.close();
    }
}