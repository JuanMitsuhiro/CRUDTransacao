package br.edu.fateczl.TransacaoEmpresa.persistence;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import br.edu.fateczl.TransacaoEmpresa.model.Transacao;


@Repository
public class TransacaoDao  implements ICrud<Transacao>{

	@Autowired
	private GenericDao gDao;

	@Override
	public Transacao buscar(Transacao transacao) throws SQLException, ClassNotFoundException {
		Connection c = gDao.getConnection();
		String tipo = transacao.getTipo();
		String sql = "SELECT codigoProduto, quantidade FROM "+tipo+" WHERE codigoTransacao = ?";
		PreparedStatement ps = c.prepareStatement(sql);
		ps.setInt(1,transacao.getCodigoTransacao());
		ResultSet rs = ps.executeQuery();
		if (rs.next()) {
			transacao.setCodigoProduto(rs.getInt("codigoProduto"));
			transacao.setQuantidade(rs.getInt("quantidade"));
		}
		rs.close();
		ps.close();
		return transacao;
	}

	@Override
	public List<Transacao> listar(String tipo) throws SQLException, ClassNotFoundException {
		List<Transacao> transacoes = new ArrayList<>();
		Connection c = gDao.getConnection();
		String sql = "SELECT codigoTransacao, codigoProduto, quantidade, valorTotal FROM " +tipo;
		PreparedStatement ps = c.prepareStatement(sql);
		ResultSet rs = ps.executeQuery();
		while (rs.next()) {
			Transacao transacao = new Transacao();
			transacao.setCodigoTransacao(rs.getInt("codigoTransacao"));
			transacao.setCodigoProduto(rs.getInt("codigoProduto"));
			transacao.setQuantidade(rs.getInt("quantidade"));
			transacao.setValorTotal(rs.getLong("valorTotal"));
			
			transacoes.add(transacao);
		}
		rs.close();
		ps.close();
		return transacoes;
	}

	
	@Override
	public String inserir(Transacao transacao) throws SQLException, ClassNotFoundException {
		Connection c = gDao.getConnection();
		String sql = "{CALL sp_transacao(?,?,?,?,?,?)}";
		CallableStatement cs = c.prepareCall(sql);
		cs.setString(1, "I");
		cs.setString(2, transacao.getTipo().substring(0, 1));
		cs.setInt(3, transacao.getCodigoTransacao());
		cs.setInt(4, transacao.getCodigoProduto());
		cs.setInt(5, transacao.getQuantidade());
		
		cs.registerOutParameter(6, Types.VARCHAR);
		cs.execute();
		
		String saida = cs.getString(6);
		cs.close();
		
		return saida;
	}

	@Override
	public String atualizar(Transacao transacao) throws SQLException, ClassNotFoundException {
		Connection c = gDao.getConnection();
		String sql = "{CALL sp_transacao(?,?,?,?,?,?)}";
		CallableStatement cs = c.prepareCall(sql);
		cs.setString(1, "U");
		cs.setString(2, transacao.getTipo());
		cs.setInt(3, transacao.getCodigoTransacao());
		cs.setInt(4, transacao.getCodigoProduto());
		cs.setInt(5, transacao.getQuantidade());
		
		cs.registerOutParameter(6, Types.VARCHAR);
		cs.execute();
		
		String saida = cs.getString(6);
		cs.close();
		
		return saida;

	}

	@Override
	public String excluir(Transacao transacao) throws SQLException, ClassNotFoundException {
		Connection c = gDao.getConnection();
		String sql = "{CALL sp_transacao(?,?,?,?,?,?)}";
		CallableStatement cs = c.prepareCall(sql);
		cs.setString(1, "D");
		cs.setString(2, transacao.getTipo());
		cs.setNull(3, transacao.getCodigoTransacao());
		cs.setNull(4, Types.INTEGER);
		cs.setNull(5, Types.INTEGER);
		
		cs.registerOutParameter(6, Types.VARCHAR);
		cs.execute();
		
		String saida = cs.getString(6);
		cs.close();
		
		return saida;
	}
	
}
