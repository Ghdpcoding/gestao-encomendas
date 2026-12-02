package br.edu.uniesp.assistencia.internal.encomenda.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
public record ItemEncomendaRequest(@NotNull Long produtoId,@NotNull @Positive Integer quantidade,
 @Size(max=1000) String especificacaoPersonalizacao,@NotNull @DecimalMin("0.01") @Digits(integer=10,fraction=2) BigDecimal precoUnitario) {}
