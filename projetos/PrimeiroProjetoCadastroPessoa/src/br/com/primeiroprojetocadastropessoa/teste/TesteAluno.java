package br.com.primeiroprojetocadastropessoa.teste;

import br.com.primeiroprojetocadastropessoa.model.Aluno;

public class TesteAluno {

	public static void main(String[] args) {
        Aluno aluno = new Aluno();
		
		aluno.setNome("Icaro");
		aluno.setIdade(23);
		aluno.setRm(190585);
		
		System.out.println("Nome do aluno: " + aluno.getNome());
		System.out.println("Idade do aluno: " + aluno.getIdade());
		System.out.println("Rm do aluno: " + aluno.getRm());
	}

}
