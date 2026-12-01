import java.util.Scanner;
public class heriquevetor3 {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		int quantidadeAlunos, quantidadeDisciplinas, aprovados = 0, reprovados = 0, aluno;
		int disciplina;
		float mediaGeral, somaNotas = 0, somaMedias = 0;
		String[] nomes;
		float[][] notas;
		float[] medias;
		System.out.println("Quantidade de alunos: ");
		quantidadeAlunos = entrada.nextInt();
		System.out.println("Quantidade de disciplinas: ");
		quantidadeDisciplinas = entrada.nextInt();
		nomes = new String[quantidadeAlunos];
		notas = new float[quantidadeAlunos][quantidadeDisciplinas];
		medias = new float[quantidadeAlunos];
		for (aluno = 0; aluno < quantidadeAlunos; aluno = aluno + 1) {
			System.out.println("Nome do aluno "+ (aluno + 1)+ ": ");
			nomes[aluno] = entrada.nextLine();
			for (disciplina = 0; disciplina < quantidadeDisciplinas; disciplina = disciplina + 1)
			{
				System.out.println("Nota da disciplina "+ (disciplina + 1)+" para "+ nomes[aluno]+ ": ");
				notas[aluno][disciplina] = entrada.nextFloat();
				somaNotas = somaNotas + notas[aluno][disciplina];
			}
			medias[aluno] = somaNotas / quantidadeDisciplinas;
			somaMedias = somaMedias + medias[aluno];
			if (medias[aluno] >= 6.0) {
				aprovados = aprovados + 1;
			}
			else {
				reprovados = reprovados + 1;
			}
		}
		mediaGeral = somaMedias / quantidadeAlunos;
		System.out.println("\n===== RELATORIO DA TURMA =====");
		for (aluno = 0; aluno < quantidadeAlunos; aluno = aluno + 1) {
		System.out.println("Aluno: "+ nomes[aluno]);
		for (disciplina = 0; disciplina < quantidadeDisciplinas; disciplina = disciplina + 1)
		{
			System.out.println("Disciplina"+ (disciplina + 1)+ notas[aluno][disciplina]);
		}
			System.out.println("Media individual: "+ medias[aluno]);
		}
		System.out.println("Media geral da turma: "+ mediaGeral);
		System.out.println("Alunos com media igual ou superior a 6,0: "+ aprovados);
		System.out.println("Alunos com media inferior a 6,0: "+ reprovados);
	} 
}