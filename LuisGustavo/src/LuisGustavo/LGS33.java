package LuisGustavo;

import java.util.Scanner;

public class LGS33 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*********************************");
        System.out.println("* Aluno: luis Gustavo - 0025228 ");
        System.out.println("* Classe LGS33 - Menu com opção de sair");
        System.out.println("*********************************");
        Scanner leitor = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("1 - Mensagem");
            System.out.println("2 - Sair");
            System.out.print("Escolha: ");
            opcao = leitor.nextInt();

            if (opcao == 1) {
                System.out.println("Você escolheu a mensagem!");
            }

        } while (opcao != 2);

        leitor.close();
    }
}