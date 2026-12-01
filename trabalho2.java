import java.util.Scanner;
public class heriquevetor2 {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		inteiro: i, maior, menor, pares, impares;

		int[] numeros = novo real[10];
		i = 0;
		pares = 0;
		impares = 0;
		while (i < 10) {
			System.out.println("Informe o número ", i, ": ");
			leia(numeros[i]);
			i = i + 1;
		}
		maior = numeros[0];
		menor = numeros[0];

		for (i = 0; i < 10; i = i + 1) {
			if (numeros[i] > maior) {
				maior = numeros[i];
			}
			if (numeros[i] < menor) {
				menor = numeros[i];
			}
			if (numeros[i] % 2 = 0) {
				pares = pares + 1;
			}
			else
				impares = impares + 1;
			}
		}

		 System.out.println("Números cadastrados: ");

		 para (i = 0; i < 10; i = i + 1) faca
		 System.out.println("Número [", i, "]: ", numeros[i]);
		 fimpara;
		 System.out.println("Maior número: ", maior);
		 System.out.println("Menor número: ", menor);
		 System.out.println("Quantidade de números pares: ", pares);
		 System.out.println("Quantidade de números impares: ", impares);

}