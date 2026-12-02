package br.edu.uniesp.assistencia.internal.produto.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
public record AtualizarProdutoRequest(@NotBlank @Size(max=120) String nome, @Size(max=1000) String descricao,
        @NotNull @DecimalMin("0.01") @Digits(integer=10, fraction=2) BigDecimal precoBase) {}
