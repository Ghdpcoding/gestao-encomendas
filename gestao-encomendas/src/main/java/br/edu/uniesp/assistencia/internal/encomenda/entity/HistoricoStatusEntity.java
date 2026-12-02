package br.edu.uniesp.assistencia.internal.encomenda.entity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
@Entity @Getter @NoArgsConstructor(access=AccessLevel.PROTECTED) @Table(name="historico_status_encomenda")
public class HistoricoStatusEntity {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="encomenda_id",nullable=false) private EncomendaEntity encomenda;
 @Enumerated(EnumType.STRING) @Column(length=30) private StatusEncomenda statusAnterior;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=30) private StatusEncomenda novoStatus;
 @Column(length=500) private String observacao;
 @Column(nullable=false) private LocalDateTime criadoEm;
 public HistoricoStatusEntity(StatusEncomenda anterior,StatusEncomenda novo,String observacao){this.statusAnterior=anterior;this.novoStatus=novo;this.observacao=observacao;this.criadoEm=LocalDateTime.now();}
 public void associarEncomenda(EncomendaEntity encomenda){this.encomenda=encomenda;}
}
