package br.com.terceiroProjeto;

public class Teste {

	public static void main(String[] args)	
	{
		String nome = "Lucas";
		String sobrenome = "Soler";
		int idade = 32;
		
		// Exemplo 1 da IA
		System.out.println("Olá, meu nome é " + nome + " " + sobrenome + " e eu tenho " + idade + " anos.");

		// Exemplo 2 da IA
		System.out.printf("Olá, meu nome é %s %s e eu tenho %d anos.", nome, sobrenome, idade);

		//Exemplo 3 da IA 
		String mensagem = """
			    \n Dados do Usuário:
			    Nome Completo: %s %s
			    Idade: %d anos
			    """.formatted(nome, sobrenome, idade);

			System.out.println(mensagem);

			
			
		
	}

}
