package LuisGustavo;

import java.util.Scanner;

public class LGS40 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        System.out.println("*********************************");
        System.out.println("* Aluno: luis Gustavo - 0025228 ");
        System.out.println("* Classe LGS40 - Ler números e mostrar o maior (até digitar negativo)");
        System.out.println("*********************************");

        Scanner leitor = new Scanner(System.in);

        int numero;
        int maior = Integer.MIN_VALUE;

        do {
            System.out.print("Digite um número (negativo para parar): ");
            numero = leitor.nextInt();

            if (numero >= 0 && numero > maior) {
                maior = numero;
            }

        } while (numero >= 0);

        System.out.println("Maior número digitado: " + maior);

        leitor.close();
    }
}
