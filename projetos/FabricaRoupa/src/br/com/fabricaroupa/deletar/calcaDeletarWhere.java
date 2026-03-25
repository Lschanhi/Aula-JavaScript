package br.com.fabricaroupa.deletar;

import java.sql.Connection;

import javax.swing.JOptionPane;

import br.com.fabricaroupa.conexao.Conexao;
import br.com.fabricaroupa.dao.CalcaDAO;
import br.com.fabricaroupa.model.Calca;



public class calcaDeletarWhere {

	public static void main(String[] args) {
		Connection con = Conexao.abrirConexao();
		
		Calca calca = new Calca();
		CalcaDAO docedao = new CalcaDAO(con);
		
		calca.setPeso(Double.parseDouble(JOptionPane.showInputDialog
						("Digite o peso na qual quer Apagar: ")));
		
		
		System.out.println(docedao.deletarWhere(calca));
		Conexao.fecharConexao(con);

	}

}
