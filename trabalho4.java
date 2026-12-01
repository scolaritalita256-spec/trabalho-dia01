import java.util.Scanner;
public class heriquevetor4 {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		int funcionarios, quantidadeVendas, acimaMeta = 0, abaixoMeta = 0, i = 0, j = 0;
		float[][] vendas;
		float[] totais;
		float totalFuncionario, totalEmpresa = 0;
		System.out.println("Informe a quantidade de funcionarios: ");
		funcionarios = entrada.nextInt();
		vendas = new float[funcionarios][];
		totais = new float[funcionarios];
		for (int fila = 0; fila < funcionarios; fila = fila + 1) {
			System.out.println("Informe a quantidade de vendas do funcionario "+ fila+ ": ");
			quantidadeVendas = entrada.nextInt();
			vendas[fila] = new float[quantidadeVendas];
			totalFuncionario = 0;
			for (int coluna = 0; coluna < quantidadeVendas; coluna = coluna + 1) {
				System.out.println("Informe o valor da venda ["+ fila+ "]["+ coluna+ "]: R$ ");
				vendas[i][j] = entrada.nextFloat();
				totalFuncionario = totalFuncionario + vendas[fila][coluna];
			}
			totais[fila] = totalFuncionario;
			totalEmpresa = totalEmpresa + totalFuncionario;
			if (totais[fila] >= 1000) {
				acimaMeta = acimaMeta + 1;
			}
			else {
				abaixoMeta = abaixoMeta + 1;
			}
		}
		System.out.println("=== Vendas cadastradas ===");
		for (int fila = 0; fila < funcionarios; fila = fila + 1) {
			System.out.println("Funcionario "+ fila);
			System.out.println("Vendas realizadas:");
			for (int coluna = 0; coluna < fila; coluna = coluna + 1) {
				System.out.println("Venda ["+ fila+ "]["+ coluna+ "]: R$ " + vendas[fila][coluna]);
			}
			System.out.println("Total vendido pelo funcionario: R$ " + totais[fila]);
		}
		System.out.println("=== Resultado da empresa ===");
		System.out.println("Total vendido pela empresa: R$ " + totalEmpresa);
		System.out.println("Funcionarios com vendas >= R$ 1.000,00: " + acimaMeta);
		System.out.println("Funcionarios com vendas < R$ 1.000,00: " + abaixoMeta);

	} 
}