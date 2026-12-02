package br.edu.uniesp.assistencia.internal.encomenda.dto;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
public record AtualizarEncomendaRequest(@NotNull @FutureOrPresent LocalDate prazoEntrega,@Size(max=1500) String observacao) {}
