package br.com.primeiroprojetocadastropessoa.teste;
import javax.swing.JOptionPane;
import br.com.primeiroprojetocadastropessoa.model.Funcionario;

public class TesteFuncionario {

	public static void main(String[] args) 
	{	
		Funcionario funcionario = new Funcionario();
		
		funcionario.setNome(JOptionPane.showInputDialog("Digite Seu Nome: "));
		funcionario.setIdade(Integer.parseInt(JOptionPane.showInputDialog
							("Digite sua Idade :")));
		funcionario.setSalario(Double.parseDouble(JOptionPane.showInputDialog
							("Digite seu Salário :")));
		
		System.out.println("Nome do Funcionário: " + funcionario.getNome());
		System.out.println("Idade: " + funcionario.getIdade());
		System.out.println("Sálario: R$" + funcionario.getSalario());
		
		

	}

}
