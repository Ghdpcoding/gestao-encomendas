package br.edu.uniesp.assistencia.internal.encomenda.entity;

import br.edu.uniesp.assistencia.internal.produto.entity.ProdutoEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "itens_encomenda")
public class ItemEncomendaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "encomenda_id", nullable = false)
    private EncomendaEntity encomenda;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "produto_id", nullable = false)
    private ProdutoEntity produto;
    @Column(nullable = false)
    private Integer quantidade;
    @Column(length = 1000)
    private String especificacaoPersonalizacao;
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal precoUnitario;

    public ItemEncomendaEntity(ProdutoEntity produto, Integer quantidade, String especificacao, BigDecimal precoUnitario) {
        this.produto = produto;
        this.quantidade = quantidade;
        this.especificacaoPersonalizacao = especificacao;
        this.precoUnitario = precoUnitario;
    }

    public void associarEncomenda(EncomendaEntity encomenda) {
        this.encomenda = encomenda;
    }

    public BigDecimal calcularSubtotal() {
        return precoUnitario.multiply(BigDecimal.valueOf(quantidade));
    }
}
