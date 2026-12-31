package tabuada;

import javax.swing.JOptionPane;

public class main {

	public static void main(String[] args) {

		int numero = Integer.parseInt(JOptionPane.showInputDialog("Insira o número que será multiplicado"));
		int vezes = Integer.parseInt(JOptionPane.showInputDialog("insira a quantidade de vezes que esse numero será multiplicado"));
		String tabuada = "-Tabuada do " + numero + "\n";
		
		if (vezes <= 0 || numero <= 0) {
			JOptionPane.showMessageDialog(null, "insira penas numeros validos");
		}
		
		   for (int contador = 1; contador <= vezes; contador++)
		   {
			   tabuada += numero * contador + "\n";
			   JOptionPane.showMessageDialog(null, tabuada);
	}

		   
}
}