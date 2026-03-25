package br.com.fabricaroupa.deletar;

import java.sql.Connection;

import br.com.fabricaroupa.conexao.Conexao;
import br.com.fabricaroupa.dao.CalcaDAO;



public class calcaDeletar {

	public static void main(String[] args) {
		Connection con = Conexao.abrirConexao();
		
		CalcaDAO docedao = new CalcaDAO(con);
		
		System.out.println(docedao.deletar());
		Conexao.fecharConexao(con);

	}

}
