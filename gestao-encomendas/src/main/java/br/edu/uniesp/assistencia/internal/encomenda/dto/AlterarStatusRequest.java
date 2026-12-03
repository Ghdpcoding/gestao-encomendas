package br.edu.uniesp.assistencia.internal.encomenda.dto;
import br.edu.uniesp.assistencia.internal.encomenda.entity.StatusEncomenda;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
public record AlterarStatusRequest(@NotNull StatusEncomenda status,@Size(max=500) String observacao) {}
//Modulo de status e historico