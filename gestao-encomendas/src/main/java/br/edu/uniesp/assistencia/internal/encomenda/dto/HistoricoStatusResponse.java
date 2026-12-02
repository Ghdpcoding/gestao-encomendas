package br.edu.uniesp.assistencia.internal.encomenda.dto;
import br.edu.uniesp.assistencia.internal.encomenda.entity.StatusEncomenda;
import java.time.LocalDateTime;
public record HistoricoStatusResponse(Long id,StatusEncomenda statusAnterior,StatusEncomenda novoStatus,String observacao,LocalDateTime criadoEm) {}
