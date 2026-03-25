package br.com.fabricaroupa.teste;

import java.awt.Color;
import java.sql.Connection;

import javax.swing.JColorChooser;
import javax.swing.JOptionPane;

import br.com.fabricaroupa.conexao.Conexao;
import br.com.fabricaroupa.dao.CalcaDAO;
import br.com.fabricaroupa.model.Calca;


public class CalcaInserir {

	public static void main(String[] args) {
		
		Connection con = Conexao.abrirConexao();

		Calca calca = new Calca();
		CalcaDAO calcadao = new CalcaDAO(con);////////
		calca.setTipoTecido(JOptionPane.showInputDialog("Qual tecido da sua calça: "));
		 
		 Color corSelecionada = JColorChooser.showDialog(null, "Escolha a cor da calça: ", Color.WHITE);
		 calca.setCor(corSelecionada);
		 calca.setQuantidadeBotao(Integer.parseInt(JOptionPane
				 .showInputDialog("Qual a quantidade de botões: ")));
		 calca.setPeso(Double.parseDouble(JOptionPane.showInputDialog("Qual o peso da calça: ")));
		System.out.println(calcadao.inserir(calca));
		Conexao.fecharConexao(con);
	}

}
