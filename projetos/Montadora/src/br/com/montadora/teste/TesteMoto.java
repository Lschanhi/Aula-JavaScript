package br.com.montadora.teste;
import javax.swing.JOptionPane;

import br.com.montadora.model.Moto;

public class TesteMoto {

	public static void main(String[] args) {
		Moto moto = new Moto();
		
		moto.setFabricante(JOptionPane.showInputDialog("Qual o fabricante: "));
		moto.setModelo(JOptionPane.showInputDialog("Qual o modelo: "));
		moto.setAno(Integer.parseInt(JOptionPane.showInputDialog("Qual o ano: ")));
		moto.setAdesivo(JOptionPane.showInputDialog("qual a Adesivagem: "));
		moto.setPesinho(JOptionPane.showInputDialog("Qual modelo do pesinho:"));
		
		System.out.println(moto.getFabricante());
		System.out.println(moto.getModelo());
		System.out.println(moto.getAno());
		System.out.println(moto.getAdesivo());
		System.out.println(moto.getPesinho());
	}

}
