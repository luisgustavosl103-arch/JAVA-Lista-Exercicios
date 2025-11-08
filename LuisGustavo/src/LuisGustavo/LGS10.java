package LuisGustavo;

import java.util.Scanner;

public class LGS10 {

    public static void main(String[] args) {
        
    	System.out.println("*********************************");
		System.out.println("* Aluno: luis Gustavo - 0025228 ");
		System.out.println("* Classe LGS10 - Ano bissexto");
		System.out.println("*********************************");

        Scanner leitor = new Scanner(System.in);
        
        System.out.print("Digite um ano : ");
        int ano = leitor.nextInt();
        

        if ( (ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0) ) {
            System.out.println("O ano " + ano + " É um ano bissexto.");
        } else {
            System.out.println("O ano " + ano + " NÃO é um ano bissexto.");
        }
        
        leitor.close();
    }
}
