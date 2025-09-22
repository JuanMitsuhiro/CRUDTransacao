package br.edu.fateczl.TransacaoEmpresa.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Transacao {
	private int codigoTransacao;
	private int codigoProduto;
	private int quantidade;
	private Long valorTotal;
	private String tipo;
	
}
