package usuarioApp;

import java.util.Scanner;

public class UsuarioApp {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		float x1, x2;
		
		System.out.print("Digite o primeiro valor = ");
		x1 = input.nextFloat();
		System.out.print("Digite o segundo valor = ");
		x2 = input.nextFloat();
		System.out.println("Soma = "+soma(x1, x2));
		System.out.println("Soma = "+subtracao(x1, x2));
		System.out.println("Soma = "+multiplicacao(x1, x2));
		System.out.println("Soma = "+divisao(x1, x2));
		
	}
	
	
	public static float soma(float x1, float x2) {
		return x1 + x2;
	}
	
	public static float subtracao(float x1, float x2) {
		return x1 - x2;
	}
	
	public static float multiplicacao(float x1, float x2) {
		return x1 * x2;
	}
	
	public static float divisao(float x1, float x2) {
		if(x1 > x2) {
			return  x1 / x2;
		}
		else{
			return x2 / x1;
		}
	}
	
}
