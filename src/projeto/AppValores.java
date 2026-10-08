package projeto;

import javax.swing.*;
import java.util.ArrayList;

public class AppValores {

	public static void main(String[] args) {
		
		ArrayList<Integer> numeros = new ArrayList<>();
		int numero;
		do {
			numero = Integer.parseInt(JOptionPane.showInputDialog("Insira um número (0 para encerrar)"));
			if(numero != 0) {
				numeros.add(numero);
			}
		}while(numero != 0);
	
		numeros.sort(null);
		JOptionPane.showMessageDialog(null,"Maior número:"+numeros.getLast());
	}
	
}
