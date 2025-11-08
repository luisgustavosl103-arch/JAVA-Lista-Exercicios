package LuisGustavo;

import java.util.Scanner;

public class LGS02 {

    public static void main(String[] args) {
        
        System.out.println("*********************************");
        System.out.println("* Aluno: luis Gustavo - 0025228 ");
        System.out.println("* Classe LGS02 - Par ou Ímpar"); 
        System.out.println("*********************************");

        Scanner leitor = new Scanner(System.in); 

       
        System.out.print("Digite um número e saiba se é impar ou par: "); 

    
        int num = leitor.nextInt();

    
        if (num % 2 == 0) {
      
            System.out.println("O número " + num + " é PAR.");
        } else {
            System.out.println("O número " + num + " é ÍMPAR.");
        }
        
        leitor.close();
    }
}

