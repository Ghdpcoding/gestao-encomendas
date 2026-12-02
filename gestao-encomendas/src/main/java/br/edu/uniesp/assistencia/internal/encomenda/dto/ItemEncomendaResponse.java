package br.edu.uniesp.assistencia.internal.encomenda.dto;
import java.math.BigDecimal;
public record ItemEncomendaResponse(Long id,Long produtoId,String produtoNome,Integer quantidade,String especificacaoPersonalizacao,BigDecimal precoUnitario,BigDecimal subtotal) {}
