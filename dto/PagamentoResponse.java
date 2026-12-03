package br.edu.uniesp.assistencia.internal.encomenda.dto;

import br.edu.uniesp.assistencia.internal.encomenda.entity.FormaPagamento;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PagamentoResponse(Long id, BigDecimal valor, FormaPagamento formaPagamento, String observacao,
                                LocalDateTime realizadoEm) {
}
