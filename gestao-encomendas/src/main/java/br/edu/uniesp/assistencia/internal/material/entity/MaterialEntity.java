package br.edu.uniesp.assistencia.internal.material.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

// Entidade raiz do material e regras de integridade do saldo
@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "materiais")
public class MaterialEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String nome;

    @Column(nullable = false, length = 30)
    private String unidadeMedida;

    @Column(nullable = false, precision = 12, scale = 3)
    private BigDecimal estoqueAtual;

    @Column(nullable = false, precision = 12, scale = 3)
    private BigDecimal estoqueMinimo;

    @Column(nullable = false)
    private boolean ativo = true;

    @OneToMany(mappedBy = "material", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MovimentacaoEstoqueEntity> movimentacoes = new ArrayList<>();

    public MaterialEntity(String nome, String unidadeMedida, BigDecimal atual, BigDecimal minimo) {
        this.nome = nome;
        this.unidadeMedida = unidadeMedida;
        this.estoqueAtual = atual;
        this.estoqueMinimo = minimo;
    }

    public void alterarDados(String nome, String unidadeMedida, BigDecimal minimo) {
        this.nome = nome;
        this.unidadeMedida = unidadeMedida;
        this.estoqueMinimo = minimo;
    }

    // Valida status e saldo antes de aplicar a movimentação e vincular ao histórico
    public void registrarMovimentacao(MovimentacaoEstoqueEntity m) {
        if (!ativo) {
            throw new IllegalStateException("Material inativo não pode ter movimentação.");
        }
        if (m.getTipo() == TipoMovimentacao.ENTRADA) {
            estoqueAtual = estoqueAtual.add(m.getQuantidade());
        } else if (m.getTipo() == TipoMovimentacao.SAIDA) {
            if (estoqueAtual.compareTo(m.getQuantidade()) < 0) {
                throw new IllegalArgumentException("Estoque insuficiente para realizar a saída.");
            }
            estoqueAtual = estoqueAtual.subtract(m.getQuantidade());
        } else {
            throw new IllegalArgumentException("Tipo de movimentação inválido.");
        }
        movimentacoes.add(m);
        m.associarMaterial(this);
    }

    public void ativar() {
        ativo = true;
    }

    public void inativar() {
        ativo = false;
    }

    public boolean estaAbaixoDoMinimo() {
        return estoqueAtual.compareTo(estoqueMinimo) < 0;
    }
}
