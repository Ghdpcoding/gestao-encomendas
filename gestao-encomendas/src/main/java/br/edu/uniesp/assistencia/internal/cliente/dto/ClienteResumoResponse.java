package br.edu.uniesp.assistencia.internal.cliente.dto;

public record ClienteResumoResponse(Long id, String nome, String email, String telefone, boolean ativo) {}
