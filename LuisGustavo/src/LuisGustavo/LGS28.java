package LuisGustavo;

public class LGS28 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("*********************************");
        System.out.println("* Aluno: Luis Gustavo - 0025228 ");
        System.out.println("* Classe LGS28 - Soma dos pares entre 1 e 100");
        System.out.println("*********************************");

        int i = 1;
        int soma = 0;

        while (i <= 100) {
            if (i % 2 == 0) {
                soma += i;
            }
            i++;
        }

        System.out.println("Soma dos pares de 1 a 100: " + soma);
    }
}