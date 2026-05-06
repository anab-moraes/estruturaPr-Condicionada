package estruturaPréCondicionada;

public class Exercicio2 {

	public static void main(String[] args) {
		int i = 0, soma = 0;
		
		while (i < 15){
			i = i + 1;
			soma = soma + i;
			System.out.println("iteração " + i);

		}
		System.out.println(soma);
	}

}
