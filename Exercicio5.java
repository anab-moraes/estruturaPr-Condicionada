package estruturaPréCondicionada;

import java.util.Scanner;

public class Exercicio5 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int i=0, número, total = 0;
		while (i<10) {
			i++;
			System.out.println("Informe um número: ");
			número = ler.nextInt();
			total = total + número;
		}
		System.out.println("A soma resulta em " + total);
		
ler.close();
	}

}
