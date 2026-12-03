package br.edu.uniesp.assistencia.internal.material.dto;

import java.math.BigDecimal;

// Visão consolidada do material retornada nas listagens e alertas
public record MaterialResumoResponse(
        Long id,
        String nome,
        String unidadeMedida,
        BigDecimal estoqueAtual,
        BigDecimal estoqueMinimo,
        boolean abaixoDoMinimo,
        boolean ativo
) {}
