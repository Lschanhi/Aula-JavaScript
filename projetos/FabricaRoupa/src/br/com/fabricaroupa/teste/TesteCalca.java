package br.com.fabricaroupa.teste;
import java.awt.Color;

import javax.swing.JColorChooser;
import javax.swing.JOptionPane;

import br.com.fabricaroupa.model.*;

public class TesteCalca {

	public static void main(String[] args) {
	 Calca calca = new Calca();
	 
	 calca.setTipoTecido(JOptionPane.showInputDialog("Qual tecido da sua calça: "));
	 
	 Color corSelecionada = JColorChooser.showDialog(null, "Escolha a cor da calça: ", Color.WHITE);
	 calca.setCor(corSelecionada);
	 calca.setQuantidadeBotao(Integer.parseInt(JOptionPane
			 .showInputDialog("Qual a quantidade de botões: ")));
	 calca.setPeso(Double.parseDouble(JOptionPane.showInputDialog("Qual o peso da calça: ")));
	 
	 Color cor = calca.getCor();
	 System.out.println("Sua calça tera o tecido: " + calca.getTipoTecido() 
	 + " \ncom a cor: " + cor.getRed() + ", " + cor.getGreen() + ", " + cor.getBlue() 
	 + " \nquantidade de botão: " + calca.getQuantidadeBotao()
	 + " \ne o peso: " + calca.getPeso() + "KG");
	}

}
