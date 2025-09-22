<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-LN+7fdVzj6u52u30Kp6M/trliBMCMKTyK833zpbD+pXdCLuTusPj697FH4R/5mcr" crossorigin="anonymous">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js" integrity="sha384-ndDqU0Gzau9qJ1lfW4pNLlhNTkCfHzAVBReH9diLvGRem5+R9g2FzA8ZGN954O5Q" crossorigin="anonymous"></script>
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>

<title>Transação</title>
</head>
<body>
	<div align="center">
		<jsp:include page="menu.jsp" />
	</div>
	<br />
	<div class="conteiner" align="center">
		<h1>Cadastro de Transações</h1>
		<br />
		<form action="transacao" method="post">
			<table>
				<tr>
					<td colspan="2">
						<label for="tipo" class="form-label">Tipo</label>
					    <select id="tipo" name="tipo" class="form-select">
					        <option value="Entrada">Entrada (compra)</option>
					        <option value="Saida">Saída (venda)</option>
					    </select>
					</td>
					<td colspan="2">
						<input type="submit"
						id="botao" name="botao" value="Buscar"
						class="btn btn-info">
					</td>	
				</tr>			
				<tr>
					<td colspan="2">
						<input type="number" min="1" step="1"
						id="codigoTransacao" name="codigoTransacao" placeholder="Código Transação"
						value='<c:out value="${transacao.codigoTransacao}"/>'
						class="input-group input-group-lg" >
					</td>
					<td colspan="2">
						<input type="number" min="1" step="1"
						id="codigoProduto" name="codigoProduto" placeholder="Código Produto"
						value='<c:out value="${transacao.codigoProduto}"/>'
						class="input-group input-group-lg" >
					</td>	
					<td colspan="2">
						<input type="number" min="1" step="1"
						id="quantidade" name="quantidade" placeholder="Quantidade"
						value='<c:out value="${transacao.quantidade}"/>'
						class="input-group input-group-lg" >
					</td>
				</tr>		
				<tr>
					<td>
						<input type="submit"
						id="botao" name="botao" value="Inserir"
						class="btn btn-success">
					</td>								
					<td>
						<input type="submit"
						id="botao" name="botao" value="Atualizar"
						class="btn btn-primary">
					</td>								
					<td>
						<input type="submit"
						id="botao" name="botao" value="Excluir"
						class="btn btn-danger">
					</td>								
					<td>
						<input type="submit"
						id="botao" name="botao" value="Listar"
						class="btn btn-secondary">
					</td>								
				</tr>
			</table>
		</form>
	</div>
	<br />
	<div class="conteiner" align="center">
		<c:if test="${not empty saida}">
			<h2 style="color: blue;"><c:out value="${saida}" /></h2>
		</c:if>
	</div>
	<div class="conteiner" align="center">
		<c:if test="${not empty erro }">
			<h2 style="color: red;"><c:out value="${erro}" /></h2>
		</c:if>
	</div>
	<div class="conteiner" align="center">
		<c:if test="${not empty transacoes}">
			<table class="table table-info table-striped">
				<thead>
					<tr>
						<th>Transacao</th>
						<th>Produto</th>
						<th>Quantidade</th>
						<th>Total</th>
						<th></th>
						<th></th>
					</tr>
				</thead>
				<tbody>
					<c:forEach var="p" items="${transacoes}">
						<tr>
							<td>${p.codigoTransacao}</td>
							<td>${p.codigoProduto}</td>
							<td>${p.quantidade}</td>
							<td>${p.valorTotal}</td>
							<td><a href="transacao?acao=editar&codigoTransacao=${p.codigoTransacao}">EDITAR</a></td>
							<td><a href="transacao?acao=excluir&codigoTransacao=${p.codigoTransacao}">EXCLUIR</a></td>
						</tr>
					</c:forEach>
				</tbody>
			</table>
		</c:if>
	</div>
</body>
</html>