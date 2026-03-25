package br.com.fabricaroupa.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import br.com.fabricaroupa.model.Calca;


public class CalcaDAO {
	
	private Connection con = null;

	public Connection getCon() {
		return con;
	}

	public void setCon(Connection con) {
		this.con = con;
	}

	public CalcaDAO(Connection con) {
		setCon(con);
	}
	
	public String inserir(Calca calca) {
		String sql = "insert into calca(tipotecido, cor, peso, quantidadebotao) values (?,?,?,?)";
		try {
			PreparedStatement ps = getCon().prepareStatement(sql);
			ps.setString(1, calca.getTipoTecido());
			ps.setString(2, calca.getCor().getRed() + "," + calca.getCor().getGreen() + "," + calca.getCor().getBlue());
			ps.setDouble(3, calca.getPeso());
			ps.setInt(4, calca.getQuantidadeBotao());
			if (ps.executeUpdate() > 0) {
				return "Inserido com sucesso";
			} else {
				return "Erro inserir";
			}
		} catch (SQLException e) {
			return e.getMessage();
		}
	}
	
	
	// deletar
	
		public String deletar() {
			String sql = "delete from calca";
			try {
				PreparedStatement ps = getCon().prepareStatement(sql);
				
				if (ps.executeUpdate() > 0) {
					return "Deletado com sucesso";
				} else {
					return "Erro deletar";
				}
			} catch (SQLException e) {
				return e.getMessage();
			}
		}
		
		// deletar com where
		
		
		public String deletarWhere(Calca calca) {
			String sql = "delete from calca where peso =(?)";
			try {
				PreparedStatement ps = getCon().prepareStatement(sql);
				ps.setDouble(1, calca.getPeso());
				
				if (ps.executeUpdate() > 0) {
					return "Deletado com sucesso";
				} else {
					return "Erro deletar";
				}
			} catch (SQLException e) {
				return e.getMessage();
			}
		}
}

