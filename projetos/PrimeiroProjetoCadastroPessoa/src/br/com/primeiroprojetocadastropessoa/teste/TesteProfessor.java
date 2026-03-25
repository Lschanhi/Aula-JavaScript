package br.com.primeiroprojetocadastropessoa.teste;
import javax.swing.JOptionPane;

import br.com.primeiroprojetocadastropessoa.model.Professor;

public class TesteProfessor {

	public static void main(String[] args) {
		
		Professor professor = new Professor();
		
		professor.setNome(JOptionPane.showInputDialog("Digite seu nome: "));
		professor.setIdade(Integer.parseInt(JOptionPane.showInputDialog("Digite sua idade: ")));
		professor.setSalario(Double.parseDouble(JOptionPane.showInputDialog("Digite o seu salario: ")));
		
		System.out.println("Nome do professor: " + professor.getNome());
		System.out.println("Idade: " + professor.getIdade());
		System.out.println("Sálario: R$" + professor.getSalario());

	}

}
