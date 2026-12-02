package br.edu.uniesp.assistencia.internal.produto.entity;

import br.edu.uniesp.assistencia.internal.encomenda.entity.ItemEncomendaEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity @Getter @NoArgsConstructor(access = AccessLevel.PROTECTED) @Table(name = "produtos")
public class ProdutoEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false, length = 120) private String nome;
    @Column(length = 1000) private String descricao;
    @Column(nullable = false, precision = 12, scale = 2) private BigDecimal precoBase;
    @Column(nullable = false) private boolean ativo = true;
    @OneToMany(mappedBy = "produto") private List<ItemEncomendaEntity> itensEncomenda = new ArrayList<>();
    public ProdutoEntity(String nome, String descricao, BigDecimal precoBase) {
        this.nome = nome; this.descricao = descricao; this.precoBase = precoBase;
    }
    public void alterarDados(String nome, String descricao, BigDecimal precoBase) {
        this.nome = nome; this.descricao = descricao; this.precoBase = precoBase;
    }
    public void ativar() { ativo = true; }
    public void inativar() { ativo = false; }
}
