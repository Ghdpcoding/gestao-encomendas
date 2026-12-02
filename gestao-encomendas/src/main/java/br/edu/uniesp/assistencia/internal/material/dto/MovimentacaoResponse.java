package br.edu.uniesp.assistencia.internal.material.dto;
import br.edu.uniesp.assistencia.internal.material.entity.TipoMovimentacao;
import java.math.BigDecimal;
import java.time.LocalDateTime;
public record MovimentacaoResponse(Long id,TipoMovimentacao tipo,BigDecimal quantidade,String motivo,LocalDateTime criadoEm) {}
