package br.edu.uniesp.assistencia.internal.encomenda.dto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.util.List;
public record CriarEncomendaRequest(@NotNull Long clienteId,@NotNull @FutureOrPresent LocalDate prazoEntrega,
 @Size(max=1500) String observacao,@NotEmpty List<@Valid ItemEncomendaRequest> itens) {}
