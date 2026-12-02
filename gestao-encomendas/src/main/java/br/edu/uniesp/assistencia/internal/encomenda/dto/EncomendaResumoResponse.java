package br.edu.uniesp.assistencia.internal.encomenda.dto;
import br.edu.uniesp.assistencia.internal.encomenda.entity.StatusEncomenda;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
public record EncomendaResumoResponse(Long id,Long clienteId,String clienteNome,LocalDateTime criadaEm,LocalDate prazoEntrega,StatusEncomenda status,BigDecimal valorTotal,BigDecimal valorPago,BigDecimal saldoPendente) {}
