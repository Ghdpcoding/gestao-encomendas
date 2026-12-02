package br.edu.uniesp.assistencia.internal.produto.dto;
import java.math.BigDecimal;
public record ProdutoResumoResponse(Long id, String nome, String descricao, BigDecimal precoBase, boolean ativo) {}
