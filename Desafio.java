package estruturaPréCondicionada;

import java.util.Scanner;

public class Desafio {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		String resposta;
		String escolha;
		String[] gabarito = { "A", "B", "C", "D", "E", "E", "D", "C", "B", "A" };
		int i = 0, nota = 0;

		do {
			System.out.println("Você deseja verificar as notas?");
			escolha = ler.next().toUpperCase();
			if (escolha.equals("SIM")) {
				while (i < 10) {
					System.out.println("Informe a resposta da questão " + (i + 1) + ":");
					resposta = ler.next();

					if (resposta.equals(gabarito[i])) {
						nota++;
					}
					i++;
					
				}

			}
			System.out.println("Sua nota foi: " + nota);
			 System.out.println("Deseja refazer o teste?");
		        escolha = ler.next().toUpperCase();
			
		} while (escolha.equals("sim"));

		ler.close();
	}

}
