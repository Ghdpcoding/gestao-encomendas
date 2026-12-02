package br.edu.uniesp.assistencia.internal.encomenda.dto;
import br.edu.uniesp.assistencia.internal.encomenda.entity.StatusEncomenda;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
public record EncomendaDetalheResponse(Long id,Long clienteId,String clienteNome,LocalDateTime criadaEm,LocalDate prazoEntrega,String observacao,StatusEncomenda status,BigDecimal valorTotal,BigDecimal valorPago,BigDecimal saldoPendente,List<ItemEncomendaResponse> itens) {}
