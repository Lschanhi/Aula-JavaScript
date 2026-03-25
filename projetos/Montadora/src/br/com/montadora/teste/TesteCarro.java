package br.com.montadora.teste;
import javax.swing.JOptionPane;

import br.com.montadora.model.Carro;

public class TesteCarro {

	public static void main(String[] args) {
		Carro carro = new Carro();
		
		carro.setFabricante(JOptionPane.showInputDialog("Qual o fabricante: "));
		carro.setModelo(JOptionPane.showInputDialog("Qual o modelo: "));
		carro.setAno(Integer.parseInt(JOptionPane.showInputDialog("Qual o ano: ")));
		carro.setModelovolante(JOptionPane.showInputDialog("Qual o modelo do volante: "));
		carro.setEspacoportamalas(Integer.parseInt(JOptionPane.showInputDialog("Qual espaço do portamalas em litragem:")));
		
		System.out.println(carro.getFabricante());
		System.out.println(carro.getModelo());
		System.out.println(carro.getAno());
		System.out.println(carro.getModelovolante());
		System.out.println(carro.getEspacoportamalas());
		

	}

}
