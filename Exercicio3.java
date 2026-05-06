package estruturaPréCondicionada;

import java.util.Scanner;

public class Exercicio3 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		String nome;
		int i = 0;
		
		
		System.out.println("Informe seu nome: ");
		nome = ler.next();
		
		while (i < 10) {
			i = i + 1;
			System.out.println(nome);
		}
		
ler.close();
	}

}
