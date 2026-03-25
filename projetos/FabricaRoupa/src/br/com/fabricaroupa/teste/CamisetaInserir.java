package br.com.fabricaroupa.teste;

import java.awt.Color;
import java.sql.Connection;

import javax.swing.JColorChooser;
import javax.swing.JOptionPane;

import br.com.fabricaroupa.conexao.Conexao;
import br.com.fabricaroupa.dao.*;
import br.com.fabricaroupa.model.*;

public class CamisetaInserir {
	
public static void main(String[] args) {
		
		Connection con = Conexao.abrirConexao();

			Camiseta camiseta = new Camiseta();
			CamisetaDAO camisetadao = new CamisetaDAO(con);////////
			camiseta.setTipoTecido(JOptionPane.showInputDialog("Qual tecido da sua Camiseta: "));
			 
			 Color corSelecionada = JColorChooser.showDialog(null, "Escolha a cor da Camiseta: ", Color.WHITE);
			 camiseta.setCor(corSelecionada);
			 camiseta.setPeso(Double.parseDouble(JOptionPane.showInputDialog("Qual o peso da camiseta: ")));
			 camiseta.setTipoManga(JOptionPane.showInputDialog("Qual é o tipo da manga: "));
			 
		System.out.println(camisetadao.inserir(camiseta));
		Conexao.fecharConexao(con);
	}

}
