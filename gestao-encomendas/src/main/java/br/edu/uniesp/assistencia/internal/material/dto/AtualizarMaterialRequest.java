package br.edu.uniesp.assistencia.internal.material.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

// Dados permitidos para edição cadastral (saldo só muda via movimentação)
public record AtualizarMaterialRequest(
        @NotBlank @Size(max = 120) String nome,
        @NotBlank @Size(max = 30) String unidadeMedida,
        @NotNull @DecimalMin("0.000") @Digits(integer = 9, fraction = 3) BigDecimal estoqueMinimo
) {}
