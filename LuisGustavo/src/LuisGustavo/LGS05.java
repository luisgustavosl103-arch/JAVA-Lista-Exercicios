package LuisGustavo;

import java.util.Scanner;

public class LGS05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("*********************************");
		System.out.println("* Aluno: luis Gustavo - 0025228 ");
		System.out.println("* Classe LGS05 - Notas e aprovações ");
		System.out.println("*********************************");
	Scanner leitor = new Scanner(System.in);
	
	System.out.println("Digite a nota do aluno:");
	
	double nota = leitor.nextDouble();
	
	if (nota >= 6) {
		System.out.println("O aluno está aprovado");
	}else {
		System.out.println("O aluno está reprovado");
	}
	leitor.close();
	
	
	
	
	
	}

}
