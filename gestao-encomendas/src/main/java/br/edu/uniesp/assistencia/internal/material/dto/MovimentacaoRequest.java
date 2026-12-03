package br.edu.uniesp.assistencia.internal.material.dto;

import br.edu.uniesp.assistencia.internal.material.entity.TipoMovimentacao;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

// Requisição para registrar entrada ou saída de estoque (quantidade > 0)
public record MovimentacaoRequest(
        @NotNull TipoMovimentacao tipo,
        @NotNull @DecimalMin(value = "0.001") @Digits(integer = 9, fraction = 3) BigDecimal quantidade,
        @NotBlank @Size(max = 250) String motivo
) {}
