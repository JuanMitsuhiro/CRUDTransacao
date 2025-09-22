CREATE DATABASE queriesDinamicas07
GO
USE queriesDinamicas07
GO
CREATE TABLE Produto (
codigo		INT				NOT NULL,
nome		VARCHAR(100)	NOT NULL,
valor		DECIMAL(6,2)	NOT NULL

PRIMARY KEY (codigo)
)
GO
CREATE TABLE Entrada (
codigoTransacao		INT				NOT NULL,
codigoProduto		INT				NOT NULL,
quantidade			INT				NOT NULL,
valorTotal			DECIMAL(10,2)	NOT NULL

PRIMARY KEY (codigoTransacao)
FOREIGN KEY (codigoProduto) REFERENCES Produto(codigo)
)
GO
CREATE TABLE Saida (
codigoTransacao		INT				NOT NULL,
codigoProduto		INT				NOT NULL,
quantidade			INT				NOT NULL,
valorTotal			DECIMAL(10,2)	NOT NULL

PRIMARY KEY (codigoTransacao)
FOREIGN KEY (codigoProduto) REFERENCES Produto(codigo)
)
GO
CREATE PROCEDURE sp_transacao(	
								@op CHAR(1), @tipo CHAR(1), @codTransacao INT, @codProduto INT,
								@qtde INT, @saida VARCHAR(100) OUTPUT)
AS
	DECLARE @tabela VARCHAR(10),
			@total	DECIMAL(10,2),
			@query	VARCHAR(MAX),
			@erro	VARCHAR(MAX)

	IF (UPPER(@tipo) = 'E')
	BEGIN
		SET @tabela = 'Entrada'
	END
	ELSE IF (UPPER(@tipo) = 'S')
	BEGIN
		SET @tabela = 'Saida'
	END	
	
	IF(UPPER(@op) = 'D')
	BEGIN
		SET @query = 'DELETE '+@tabela+' WHERE codigoTransacao = '+CAST(@codTransacao AS VARCHAR(5))+''
	END
	ELSE IF (UPPER(@op) = 'U')
	BEGIN
		SET @total = @qtde * (SELECT valor FROM Produto WHERE codigo = @codProduto)
		SET @query = ' UPDATE ' + @tabela + ' SET codigoProduto = '+CAST(@codProduto AS VARCHAR(5))+', quantidade = '+CAST(@qtde AS VARCHAR(2))+', valorTotal = '+CAST(@total AS VARCHAR(15))+' WHERE codigoTransacao = ' + CAST(@codTransacao AS VARCHAR(5))+''
	END
	ELSE IF (UPPER(@op) = 'I')
	BEGIN
		SET @total = @qtde * (SELECT valor FROM Produto WHERE codigo = @codProduto)
		SET @query = 'INSERT INTO ' +@tabela+' VALUES ('+ CAST(@codTransacao AS VARCHAR(5)) +', '+ CAST(@codProduto AS VARCHAR(5)) +', '+ CAST(@qtde AS VARCHAR(2)) +', '+ CAST(@total AS VARCHAR(15)) +')'
	END

	
	
	BEGIN TRY
		EXEC(@query)
		SET @saida = 'OPERA��O REALIZADA COM SUCESSO.'
	END TRY
	BEGIN CATCH
		SET @erro = ERROR_MESSAGE()
		IF (@erro LIKE '%FOREIGN%')
		BEGIN
			RAISERROR('CODIGO DE PRODUTO INCORRETO.', 16, 1)
		END
		ELSE IF(@erro LIKE '%PRIMARY%')
		BEGIN
			RAISERROR('CODIGO DE TRANSACAO JA EXISTENTE.', 16, 1)
		END
	END CATCH
GO
INSERT INTO Produto (codigo, nome, valor) VALUES
(1, 'Laptop', 1500.50),
(2, 'Mouse sem fio', 25.75),
(3, 'Teclado mec�nico', 95.00),
(4, 'Monitor 27"', 750.25),
(5, 'Mousepad RGB', 18.99)
