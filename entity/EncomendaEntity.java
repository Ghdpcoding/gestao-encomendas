package br.edu.uniesp.assistencia.internal.encomenda.entity;

import br.edu.uniesp.assistencia.internal.cliente.entity.ClienteEntity;
import br.edu.uniesp.assistencia.shared.exception.RegraNegocioException;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "encomendas")
public class EncomendaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cliente_id", nullable = false)
    private ClienteEntity cliente;
    @Column(nullable = false)
    private LocalDateTime criadaEm;
    @Column(nullable = false)
    private LocalDate prazoEntrega;
    @Column(length = 1500)
    private String observacao;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private StatusEncomenda status;
    @OneToMany(mappedBy = "encomenda", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemEncomendaEntity> itens = new ArrayList<>();
    @OneToMany(mappedBy = "encomenda", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PagamentoEntity> pagamentos = new ArrayList<>();
    @OneToMany(mappedBy = "encomenda", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("criadoEm ASC")
    private List<HistoricoStatusEntity> historico = new ArrayList<>();

    public EncomendaEntity(ClienteEntity cliente, LocalDate prazoEntrega, String observacao) {
        this.cliente = cliente;
        this.prazoEntrega = prazoEntrega;
        this.observacao = observacao;
        this.criadaEm = LocalDateTime.now();
        this.status = StatusEncomenda.RECEBIDA;
        registrarHistorico(null, StatusEncomenda.RECEBIDA, "Encomenda cadastrada.");
    }

    public void adicionarItem(ItemEncomendaEntity item) {
        itens.add(item);
        item.associarEncomenda(this);
    }

    public void atualizarPrazoEObservacao(LocalDate prazo, String observacao) {
        if (status == StatusEncomenda.ENTREGUE || status == StatusEncomenda.CANCELADA)
            throw new RegraNegocioException("Não é permitido alterar uma encomenda encerrada.");
        this.prazoEntrega = prazo;
        this.observacao = observacao;
    }

    public void registrarHistorico(StatusEncomenda anterior, StatusEncomenda novo, String observacao) {
        HistoricoStatusEntity registro = new HistoricoStatusEntity(anterior, novo, observacao);
        historico.add(registro);
        registro.associarEncomenda(this);
    }

    public void alterarStatus(StatusEncomenda novo, String observacao) {
        if (novo == null) throw new RegraNegocioException("Informe o novo status.");
        if (status == novo) throw new RegraNegocioException("A encomenda já está nesse status.");
        boolean permitido = switch (status) {
            case RECEBIDA ->
                    novo == StatusEncomenda.AGUARDANDO_MATERIAL || novo == StatusEncomenda.EM_PRODUCAO || novo == StatusEncomenda.CANCELADA;
            case AGUARDANDO_MATERIAL -> novo == StatusEncomenda.EM_PRODUCAO || novo == StatusEncomenda.CANCELADA;
            case EM_PRODUCAO ->
                    novo == StatusEncomenda.AGUARDANDO_MATERIAL || novo == StatusEncomenda.PRONTA_PARA_ENTREGA || novo == StatusEncomenda.CANCELADA;
            case PRONTA_PARA_ENTREGA -> novo == StatusEncomenda.ENTREGUE || novo == StatusEncomenda.EM_PRODUCAO;
            case ENTREGUE, CANCELADA -> false;
        };
        if (!permitido)
            throw new RegraNegocioException("Transição de status não permitida: " + status + " -> " + novo + ".");
        if (novo == StatusEncomenda.ENTREGUE && calcularSaldoPendente().compareTo(BigDecimal.ZERO) > 0)
            throw new RegraNegocioException("Não é possível entregar: existe saldo pendente de pagamento.");
        StatusEncomenda anterior = status;
        status = novo;
        registrarHistorico(anterior, novo, observacao);
    }

    public BigDecimal calcularValorTotal() {
        return itens.stream().map(ItemEncomendaEntity::calcularSubtotal).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal calcularValorPago() {
        return pagamentos.stream().map(PagamentoEntity::getValor).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal calcularSaldoPendente() {
        return calcularValorTotal().subtract(calcularValorPago()).max(BigDecimal.ZERO);
    }

    public void adicionarPagamento(PagamentoEntity pagamento) {
        if (status == StatusEncomenda.CANCELADA || status == StatusEncomenda.ENTREGUE)
            throw new RegraNegocioException("Não é permitido registrar pagamento em encomenda encerrada.");
        if (pagamento.getValor().compareTo(calcularSaldoPendente()) > 0)
            throw new RegraNegocioException("O pagamento excede o saldo pendente da encomenda.");
        pagamentos.add(pagamento);
        pagamento.associarEncomenda(this);
    }
}
