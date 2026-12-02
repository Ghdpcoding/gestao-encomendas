package br.edu.uniesp.assistencia.internal.material.dto;
import java.math.BigDecimal;
public record MaterialResumoResponse(Long id,String nome,String unidadeMedida,BigDecimal estoqueAtual,BigDecimal estoqueMinimo,boolean abaixoDoMinimo,boolean ativo) {}
