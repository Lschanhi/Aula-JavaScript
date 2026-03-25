package br.com.quintoProjeto.teste;

import javax.swing.JOptionPane;

public class Teste {

	public static void main(String[] args) 
	{
		String nome = JOptionPane.showInputDialog("Digite seu Nome");
		
		int idade =	Integer.parseInt(
					JOptionPane.showInputDialog
					("Digite sua idade"));
		
		
		System.out.println(nome + " "+ " "+ idade);
	}

}
