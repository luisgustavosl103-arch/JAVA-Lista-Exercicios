package LuisGustavo;

import java.util.Scanner;

public class LGS08 {

	public static void main(String[] args) {

		System.out.println("*********************************");
		System.out.println("* Aluno: luis Gustavo - 0025228 ");
		System.out.println("* Classe LGS08 - Login simples ");
		System.out.println("*********************************");

		final String usuariocorreto = "luisgustavo";
		final String senhacorreta = "0025228";

		Scanner leitor = new Scanner(System.in);

		System.out.print("Digite seu usuário: ");
		String usuario = leitor.next();
		System.out.print("Digite sua senha: ");
		String senha = leitor.next();

		if (usuario.equals(usuariocorreto) && senha.equals(senhacorreta)) {
			System.out.println("Login bem-sucedido! Bem-vindo(a), " + usuario + ".");
		} else {
			System.out.println("Usuário ou senha incorretos Acesso negado.");
		}

		leitor.close();
	}
}