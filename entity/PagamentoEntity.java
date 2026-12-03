package br.edu.uniesp.assistencia.internal.encomenda.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "pagamentos")
public class PagamentoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "encomenda_id", nullable = false)
    private EncomendaEntity encomenda;
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal valor;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private FormaPagamento formaPagamento;
    @Column(length = 300)
    private String observacao;
    @Column(nullable = false)
    private LocalDateTime realizadoEm;

    public PagamentoEntity(BigDecimal valor, FormaPagamento formaPagamento, String observacao) {
        this.valor = valor;
        this.formaPagamento = formaPagamento;
        this.observacao = observacao;
        this.realizadoEm = LocalDateTime.now();
    }

    public void associarEncomenda(EncomendaEntity encomenda) {
        this.encomenda = encomenda;
    }
}
