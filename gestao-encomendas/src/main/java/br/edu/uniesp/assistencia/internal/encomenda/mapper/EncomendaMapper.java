package br.edu.uniesp.assistencia.internal.encomenda.mapper;
import br.edu.uniesp.assistencia.internal.encomenda.dto.*;
import br.edu.uniesp.assistencia.internal.encomenda.entity.*;
public final class EncomendaMapper {
 private EncomendaMapper(){}
 public static EncomendaResumoResponse paraResumo(EncomendaEntity e){return new EncomendaResumoResponse(e.getId(),e.getCliente().getId(),e.getCliente().getNome(),e.getCriadaEm(),e.getPrazoEntrega(),e.getStatus(),e.calcularValorTotal(),e.calcularValorPago(),e.calcularSaldoPendente());}
 public static EncomendaDetalheResponse paraDetalhe(EncomendaEntity e){return new EncomendaDetalheResponse(e.getId(),e.getCliente().getId(),e.getCliente().getNome(),e.getCriadaEm(),e.getPrazoEntrega(),e.getObservacao(),e.getStatus(),e.calcularValorTotal(),e.calcularValorPago(),e.calcularSaldoPendente(),e.getItens().stream().map(i->new ItemEncomendaResponse(i.getId(),i.getProduto().getId(),i.getProduto().getNome(),i.getQuantidade(),i.getEspecificacaoPersonalizacao(),i.getPrecoUnitario(),i.calcularSubtotal())).toList());}
 public static PagamentoResponse paraPagamento(PagamentoEntity p){return new PagamentoResponse(p.getId(),p.getValor(),p.getFormaPagamento(),p.getObservacao(),p.getRealizadoEm());}
 public static HistoricoStatusResponse paraHistorico(HistoricoStatusEntity h){return new HistoricoStatusResponse(h.getId(),h.getStatusAnterior(),h.getNovoStatus(),h.getObservacao(),h.getCriadoEm());}
}
