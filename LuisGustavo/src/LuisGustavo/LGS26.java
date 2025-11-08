package LuisGustavo;

import java.util.Scanner;

public class LGS26 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("*********************************");
        System.out.println("* Aluno: Luis Gustavo - 0025228 ");
        System.out.println("* Classe LGS26 - Número primo com while");
        System.out.println("*********************************");

        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int numero = leitor.nextInt();

        int i = 1;
        int divisores = 0;

        while (i <= numero) {
            if (numero % i == 0) {
                divisores++;
            }
            i++;
        }

        if (divisores == 2) {
            System.out.println(numero + " é primo.");
        } else {
            System.out.println(numero + " não é primo.");
        }

        leitor.close();
    }
}