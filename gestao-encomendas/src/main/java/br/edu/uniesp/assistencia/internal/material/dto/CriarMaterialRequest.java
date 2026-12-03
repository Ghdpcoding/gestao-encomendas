package br.edu.uniesp.assistencia.internal.material.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

// Dados de entrada validados para cadastro de novo material
public record CriarMaterialRequest(
        @NotBlank @Size(max = 120) String nome,
        @NotBlank @Size(max = 30) String unidadeMedida,
        @NotNull @DecimalMin("0.000") @Digits(integer = 9, fraction = 3) BigDecimal estoqueInicial,
        @NotNull @DecimalMin("0.000") @Digits(integer = 9, fraction = 3) BigDecimal estoqueMinimo
) {}
