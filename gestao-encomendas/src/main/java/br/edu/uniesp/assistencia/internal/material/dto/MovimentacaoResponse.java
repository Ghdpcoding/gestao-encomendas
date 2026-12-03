package br.edu.uniesp.assistencia.internal.material.dto;

import br.edu.uniesp.assistencia.internal.material.entity.TipoMovimentacao;
import java.math.BigDecimal;
import java.time.LocalDateTime;

// Representação de leitura de uma movimentação já registrada
public record MovimentacaoResponse(
        Long id,
        TipoMovimentacao tipo,
        BigDecimal quantidade,
        String motivo,
        LocalDateTime criadoEm
) {}
