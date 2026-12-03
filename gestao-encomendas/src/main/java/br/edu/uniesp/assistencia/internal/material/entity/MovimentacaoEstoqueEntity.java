package br.edu.uniesp.assistencia.internal.material.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

// Registro histórico imutável de cada alteração de saldo de um material
@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "movimentacoes_estoque")
public class MovimentacaoEstoqueEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "material_id", nullable = false)
    private MaterialEntity material;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private TipoMovimentacao tipo;

    @Column(nullable = false, precision = 12, scale = 3)
    private BigDecimal quantidade;

    @Column(nullable = false, length = 250)
    private String motivo;

    @Column(nullable = false)
    private LocalDateTime criadoEm;

    public MovimentacaoEstoqueEntity(TipoMovimentacao tipo, BigDecimal quantidade, String motivo) {
        this.tipo = tipo;
        this.quantidade = quantidade;
        this.motivo = motivo;
        this.criadoEm = LocalDateTime.now();
    }

    // Mantém sincronizado o lado dono da relação JPA
    public void associarMaterial(MaterialEntity material) {
        this.material = material;
    }
}
