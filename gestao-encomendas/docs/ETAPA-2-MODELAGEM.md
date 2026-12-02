# Etapa 2 — Modelagem, entidades e arquitetura

## 1. Arquitetura

**Monólito modular em camadas.** Um único deploy e banco relacional reduzem a complexidade operacional para uma pequena empresa e para o tamanho da equipe acadêmica. Os módulos são separados por domínio (`cliente`, `produto`, `material`, `encomenda`), com as camadas `controller`, `dto`, `entity`, `mapper`, `repository` e `service`, espelhando o padrão do repositório de apoio.

## 2. Entidades e atributos

| Entidade | Atributos principais | Relacionamentos |
|---|---|---|
| ClienteEntity | id: Long, nome: String, email: String, telefone: String, ativo: boolean | 1 cliente para N encomendas |
| ProdutoEntity | id: Long, nome: String, descricao: String, precoBase: BigDecimal, ativo: boolean | 1 produto para N itens de encomenda |
| MaterialEntity | id: Long, nome: String, unidadeMedida: String, estoqueAtual: BigDecimal, estoqueMinimo: BigDecimal, ativo: boolean | 1 material para N movimentações |
| MovimentacaoEstoqueEntity | id: Long, tipo: TipoMovimentacao, quantidade: BigDecimal, motivo: String, criadoEm: LocalDateTime | N movimentações para 1 material |
| EncomendaEntity | id: Long, criadaEm: LocalDateTime, prazoEntrega: LocalDate, observacao: String, status: StatusEncomenda | N encomendas para 1 cliente; 1 encomenda para N itens, pagamentos e históricos |
| ItemEncomendaEntity | id: Long, quantidade: Integer, especificacaoPersonalizacao: String, precoUnitario: BigDecimal | N itens para 1 encomenda; N itens para 1 produto |
| PagamentoEntity | id: Long, valor: BigDecimal, formaPagamento: FormaPagamento, observacao: String, realizadoEm: LocalDateTime | N pagamentos para 1 encomenda |
| HistoricoStatusEntity | id: Long, statusAnterior: StatusEncomenda, novoStatus: StatusEncomenda, observacao: String, criadoEm: LocalDateTime | N registros para 1 encomenda |

## 3. Métodos modificadores e regras de domínio

- `ClienteEntity.alterarDados`, `ativar`, `inativar`.
- `ProdutoEntity.alterarDados`, `ativar`, `inativar`.
- `MaterialEntity.alterarDados`, `registrarMovimentacao`, `ativar`, `inativar`, `estaAbaixoDoMinimo`.
- `EncomendaEntity.adicionarItem`, `atualizarPrazoEObservacao`, `alterarStatus`, `adicionarPagamento`, `calcularValorTotal`, `calcularValorPago`, `calcularSaldoPendente`.
- `ItemEncomendaEntity.calcularSubtotal`.
- `MovimentacaoEstoqueEntity.associarMaterial`, `PagamentoEntity.associarEncomenda` e `HistoricoStatusEntity.associarEncomenda` são usados para manter os vínculos da associação.

As entidades não expõem setters genéricos. As alterações passam por métodos que representam ações do negócio. O fluxo de status bloqueia transições inválidas; o sistema impede saída de estoque maior que a quantidade disponível, pagamento acima do saldo e entrega com pagamento pendente.

## 4. Relacionamentos JPA e multiplicidades

- `ClienteEntity 1 — 0..N EncomendaEntity` (`@OneToMany` / `@ManyToOne`).
- `EncomendaEntity 1 — 1..N ItemEncomendaEntity` (`@OneToMany` / `@ManyToOne`).
- `ProdutoEntity 1 — 0..N ItemEncomendaEntity` (`@OneToMany` / `@ManyToOne`).
- `EncomendaEntity 1 — 0..N PagamentoEntity` (`@OneToMany` / `@ManyToOne`).
- `EncomendaEntity 1 — 1..N HistoricoStatusEntity` (`@OneToMany` / `@ManyToOne`); o histórico inicial é registrado na criação.
- `MaterialEntity 1 — 0..N MovimentacaoEstoqueEntity` (`@OneToMany` / `@ManyToOne`).

`ItemEncomendaEntity` resolve a relação entre encomenda e produto com atributos próprios (quantidade, personalização e preço praticado), em vez de um `@ManyToMany` simples.

## 5. Justificativa de escopo

A primeira versão modela estoque por movimentação manual, mas não tenta calcular automaticamente a quantidade de cada insumo consumida por cada produto. Essa decisão mantém o projeto implementável no prazo e evita prometer um planejamento de produção que ainda depende de regras que precisam ser confirmadas com o proprietário.

O diagrama está em `diagrama-classes.puml` e `diagrama-classes.svg`.
