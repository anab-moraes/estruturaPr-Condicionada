package estruturaPréCondicionada;

import java.util.Scanner;

public class DesafioNota {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		String resposta, escolha;
		String[] gabarito = { "A", "B", "C", "D", "E", "E", "D", "C", "B", "A" };
		int nota = 0;
		do {
		    for (int i = 0; i < 10; i++) {
		    	System.out.println("Informe a resposta da questão " + (i + 1) + ":");
		        resposta = ler.next().toUpperCase();

		        if (resposta.equals(gabarito[i])) {
		            nota++;
		        }
		    }

		    System.out.println("Sua nota foi: " + nota);
		    System.out.println("Deseja refazer o teste? (SIM/NÃO)");
		    escolha = ler.next().toUpperCase();

		} while (escolha.equals("SIM"));

		ler.close();
	}

}
