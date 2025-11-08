package LuisGustavo;

import java.util.Scanner;

public class LGS09{

    public static void main(String[] args) {

    	System.out.println("*********************************");
		System.out.println("* Aluno: luis Gustavo - 0025228 ");
		System.out.println("* Classe LGS09 - Ordem crescente (três números)");
		System.out.println("*********************************");

        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        int n1 = leitor.nextInt();
        
        System.out.print("Digite o segundo número: ");
        int n2 = leitor.nextInt();
        
        System.out.print("Digite o terceiro número: ");
        int n3 = leitor.nextInt();

        System.out.println("Números digitados: " + n1 + ", " + n2 + ", " + n3);
        System.out.print("Números em ordem crescente: ");


        if (n1 <= n2 && n2 <= n3) {
            System.out.println(n1 + ", " + n2 + ", " + n3);
            
        } else if (n1 <= n3 && n3 <= n2) {
            System.out.println(n1 + ", " + n3 + ", " + n2);
            
        } else if (n2 <= n1 && n1 <= n3) {
            System.out.println(n2 + ", " + n1 + ", " + n3);
            
        } else if (n2 <= n3 && n3 <= n1) {
            System.out.println(n2 + ", " + n3 + ", " + n1);
            
        } else if (n3 <= n1 && n1 <= n2) {
            System.out.println(n3 + ", " + n1 + ", " + n2);
            
        } else {
            System.out.println(n3 + ", " + n2 + ", " + n1);
        }
        
        leitor.close();
    }
}