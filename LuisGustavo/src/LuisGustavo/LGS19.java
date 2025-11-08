package LuisGustavo;

import java.util.Scanner;

public class LGS19 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*********************************");
		System.out.println("* Aluno: luis Gustavo - 0025228 ");
		System.out.println("* Classe LGS19 - Verificar se um número é primo ");
		System.out.println("*********************************");
		Scanner leitor = new Scanner(System.in);
		
		System.out.print("Digite um número: ");
        int numero = leitor.nextInt();

        int divisores = 0;

        for (int i = 1; i <= numero; i++) {
            if (numero % i == 0) {
                divisores++;
            }
        }

        if (divisores == 2) {
            System.out.println(numero + " é primo.");
        } else {
            System.out.println(numero + " não é primo.");
        }

        leitor.close();
    }
}