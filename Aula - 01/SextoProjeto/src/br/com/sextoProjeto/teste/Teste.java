package br.com.sextoProjeto.teste;

import javax.swing.JOptionPane;

public class Teste {

	public static void main(String[] args) 
	{
		String nomeProfessor = JOptionPane.showInputDialog("Digite o Nome do seu Professor");
		
		int idadeProfessor =	Integer.parseInt(
					JOptionPane.showInputDialog
					("Digite a idade dele"));
		
		String meuNome = JOptionPane.showInputDialog("Digite seu Nome");
		
		int minhaIdade =	Integer.parseInt(
					JOptionPane.showInputDialog
					("Digite sua idade"));
		int diferenca = idadeProfessor - minhaIdade;
		
		System.out.println(	"A diferenca de idade do Professor "+ nomeProfessor 
							+" e do aluno " + meuNome + " é de: " 
							+ diferenca + " anos");
		
	}

}
