package br.edu.uniesp.assistencia.internal.encomenda.dto;

import br.edu.uniesp.assistencia.internal.encomenda.entity.FormaPagamento;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record RegistrarPagamentoRequest(
        @NotNull @DecimalMin("0.01") @Digits(integer = 10, fraction = 2) BigDecimal valor,
        @NotNull FormaPagamento formaPagamento, @Size(max = 300) String observacao) {
}
