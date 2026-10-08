package projeto;

import java.text.DecimalFormat;

import javax.swing.*;

public class Main {

	
	public static void main(String[] args) {
		int idadeNadador = Integer.parseInt(JOptionPane.showInputDialog("Digite a idade do nadador:"));
		String categoria;
		if(idadeNadador < 8 && idadeNadador > 4) {
			categoria = "Infatil A";
		} else if(idadeNadador < 11) {
			categoria = "Infatil B";
		} else if(idadeNadador < 14) {
			categoria = "Juvenil A";
		} else if(idadeNadador < 18) {
			categoria = "Juvenil B";
		}
		else {
			categoria = "Senior";
		}
		JOptionPane.showMessageDialog(null, "A categoria do Nadador é "+categoria);
	}
	
}
