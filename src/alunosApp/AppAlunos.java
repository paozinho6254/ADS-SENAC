package alunosApp;

import java.util.Scanner;

public class AppAlunos {

	public static void main(String[] args) {
		
		Scanner input = new Scanner (System.in);
		System.out.println("Digite o total de alunos: ");
		int qtdAluno = input.nextInt();
		
		String[] alunos = new String[qtdAluno];
		float[] notas = new float[qtdAluno];
		
		float nota, soma;
		for(int i = 0; i < qtdAluno; i++) {
			System.out.print("Digite o nome do "+(i+1)+" aluno: ");
			alunos[i] = input.next();
			System.out.println("Digite a nota de "+alunos[i]+": ");
			notas[i] = input.nextFloat(); 
		}
		
	}

}
