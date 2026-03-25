package br.com.zoologico.teste;
import javax.swing.JOptionPane;

import br.com.zoologico.model.*;

public class TesteFelino {

	public static void main(String[] args)
	{
		Felino tigre = new Felino();
		
		tigre.setTamanho(Double.parseDouble(JOptionPane.showInputDialog("Digite o Tamanho do Animal: ")));
		tigre.setPeso	(Double.parseDouble(JOptionPane.showInputDialog("Digite o seu peso: ")));
		tigre.setIdade	(Integer.parseInt(JOptionPane.showInputDialog("Digite a sua idade: ")));
		tigre.setTempoGestacao(Integer.parseInt(JOptionPane.showInputDialog("Digita o Tempo de Gestação: ")));
		
		
		System.out.println(	"Dados de Animal --> " + tigre.getTamanho() +" Metros, "
							+ tigre.getPeso()+"Kg, "+ tigre.getIdade()+
							" anos, "+ tigre.getTempoGestacao()+" Meses ");
		
	}

}
