package media;

import java.util.Scanner;

public class Media {
	
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		int resp;
		System.out.print("Escolha o modo da média:\n"
				+ "1 - 2 Números\n"
				+ "2 - 3 Números\n"
				+ "4 - 4 Números\n"
				+ "Resposta: ");
		resp = input.nextInt();
		
		float[] numeros = new float[resp+1];
		for(int i = 0; i < numeros.length; i++) {
			System.out.print("Digite um número: ");
			numeros[i] = input.nextFloat();
		}
		switch (resp) {
		case 1: System.out.print("Média de 2 números: "+media(numeros[0], numeros[1]));
		break;
		case 2: System.out.print("Média de 3 números: "+media(numeros[0], numeros[1], numeros[2]));
		break;
		case 3: System.out.print("Média de 4 números: "+media(numeros[0], numeros[1], numeros[2], numeros[3]));
		}
	}
	
	public static float media(float x1, float x2) {
		return (x1 + x2) / 2;	
	}	
	
	public static float media(float x1, float x2, float x3) {
		return (x1 + x2 + x3) / 3;	
	}	
	
	public static float media(float x1, float x2, float x3, float x4) {
		return (x1 + x2 + x3 + x4) / 4;	
	}	

}


