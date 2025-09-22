package br.edu.fateczl.TransacaoEmpresa.controller;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import br.edu.fateczl.TransacaoEmpresa.model.Transacao;
import br.edu.fateczl.TransacaoEmpresa.persistence.TransacaoDao;

@Controller
public class TransacaoController {

	@Autowired
	private TransacaoDao pDao;
	
	@RequestMapping(name = "transacao", value = "/transacao", method = RequestMethod.GET)
	public ModelAndView transacaoGet(
			@RequestParam Map<String, String> params,
			ModelMap model) {
		String acao = params.get("acao");
		String codigo = params.get("codigoTransacao");
		String tipo = params.get("tipo");
		Transacao t = new Transacao();
		String erro = "";
		List<Transacao> transacoes = new ArrayList<>();
		
		try {
			if (acao != null) {
				t.setCodigoTransacao(Integer.parseInt(codigo));
				
				if (acao.equalsIgnoreCase("excluir")) {
					pDao.excluir(t);
					transacoes = pDao.listar(tipo);
					t = null;
				} else {
					t = pDao.buscar(t);
					transacoes = null;
				}
			}
		} catch (SQLException | ClassNotFoundException e) {
			erro = e.getMessage();
		} finally {
			model.addAttribute("erro", erro);
			model.addAttribute("transacao", t);
			model.addAttribute("transacoes", transacoes);
			
		}
		return new ModelAndView("transacao");
	}
	
	@RequestMapping(name = "transacao", value = "/transacao", method = RequestMethod.POST)
	public ModelAndView transacaoPost(
			@RequestParam Map<String, String> params,
			ModelMap model) {
		String saida = "";
		String erro = "";
		List<Transacao> transacoes = new ArrayList<Transacao>();
		Transacao t = new Transacao();
		String cmd = "";
		
		try {
			String codTransacao = params.get("codigoTransacao");
			String codigoProduto = params.get("codigoProduto");
			String quantidade = params.get("quantidade");
			String tipo = params.get("tipo");
			cmd = params.get("botao");
			
			if (!cmd.equalsIgnoreCase("Listar")) {
				t.setTipo(tipo);
				t.setCodigoTransacao(Integer.parseInt(codTransacao));
			}
			if (cmd.equalsIgnoreCase("Inserir") || cmd.equalsIgnoreCase("Atualizar")) {
				t.setTipo(tipo);
				t.setCodigoProduto(Integer.parseInt(codigoProduto));
				t.setQuantidade(Integer.parseInt(quantidade));

			}
		
			if (cmd.equalsIgnoreCase("Inserir")) {
				saida = pDao.inserir(t);
			}
			if (cmd.equalsIgnoreCase("Atualizar")) {
				saida = pDao.atualizar(t);
			}
			if (cmd.equalsIgnoreCase("Excluir")) {
				saida = pDao.excluir(t);
			}
			if (cmd.equalsIgnoreCase("Buscar")) {
				t = pDao.buscar(t);
			}
			if (cmd.equalsIgnoreCase("Listar")) {
				transacoes = pDao.listar(tipo);
			}

		} catch (SQLException | ClassNotFoundException | NumberFormatException e) {
			saida = "";
			erro = e.getMessage();
			if (erro.contains("input string")) {
				erro = "Preencha os campos corretamente";
			}
		} finally {
			if (!cmd.equalsIgnoreCase("Buscar")) {
				t = null;
			}
			if (!cmd.equalsIgnoreCase("Listar")) {
				transacoes = null;
			}
			model.addAttribute("erro", erro);
			model.addAttribute("saida", saida);
			model.addAttribute("transacao", t);
			model.addAttribute("transacoes", transacoes);
		}

		return new ModelAndView("transacao");
	}
}