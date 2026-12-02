# Sistema de Gestão de Encomendas Personalizadas

## Documento consolidado — Etapas 1, 2 e 3

Este documento reúne a compreensão do problema, a proposta de solução, a modelagem das entidades e da arquitetura, além do planejamento de desenvolvimento e colaboração pelo GitHub. Ele acompanha o código-fonte do projeto e o diagrama UML.

**Projeto:** Sistema de Gestão de Encomendas Personalizadas  
**Tecnologias:** Java 21, Spring Boot, Spring Data JPA, Maven e banco de dados relacional  
**Arquitetura:** Monólito modular em camadas

> As decisões apresentadas representam a proposta da equipe para a primeira versão. Questões ainda dependentes de confirmação do proprietário estão identificadas na seção de levantamento de requisitos.

## Sumário

- [Etapa 1 — Compreensão do problema e proposta](#etapa-1--compreensão-do-problema-e-proposta)
- [Etapa 2 — Modelagem, entidades e arquitetura](#etapa-2--modelagem-entidades-e-arquitetura)
- [Etapa 3 — Planejamento, divisão de tarefas e GitHub](#etapa-3--planejamento-divisão-de-tarefas-e-github)
- [Roteiro integrado de apresentação](#roteiro-integrado-de-apresentação)

---

# Etapa 1 — Compreensão do problema e proposta

## 1.1. Contextualização do negócio

A empresa considerada no estudo produz e comercializa produtos personalizados sob encomenda, atendendo solicitações para aniversários, casamentos, eventos corporativos e outras ocasiões. Os pedidos chegam por WhatsApp, Instagram e atendimento presencial.

Com o crescimento da demanda, as informações passaram a ficar distribuídas entre conversas nos celulares dos funcionários, cadernos e planilhas. A empresa possui oito colaboradores nas áreas de atendimento, produção, administração e entregas, mas ainda não conta com um processo único para registrar e acompanhar as encomendas.

Esse cenário provoca falhas na comunicação entre atendimento e produção, divergências nas personalizações, prazos assumidos sem uma visão consolidada da capacidade de produção, falta de visibilidade sobre materiais e dificuldade para conferir pagamentos parciais e valores restantes.

## 1.2. Problema prioritário identificado

A prioridade é a **falta de uma fonte única e atualizada de informações sobre cada encomenda**, especialmente em relação às alterações de personalização, ao prazo de entrega e ao estado da produção.

Essa falha conecta diversos prejuízos relatados: a equipe pode produzir com informações antigas, o atendimento não consegue responder rapidamente ao cliente, o proprietário precisa consultar funcionários para saber o andamento dos pedidos e os pagamentos podem não ser conferidos adequadamente antes da entrega.

## 1.3. Solução proposta

Desenvolver uma API REST centralizada para registrar e consultar clientes, produtos, encomendas, itens e especificações de personalização. Cada encomenda terá prazo, valor total, pagamentos recebidos, saldo pendente e situação atual. As mudanças de situação serão registradas em um histórico.

A solução também contará com um módulo simples de materiais, permitindo cadastrar materiais, registrar entradas e saídas manuais e consultar quais itens estão abaixo do estoque mínimo.

## 1.4. Como a solução poderá melhorar o negócio

- A equipe de produção poderá consultar as informações atuais da encomenda em um único lugar.
- O atendimento poderá consultar a situação e o prazo sem procurar conversas antigas.
- O proprietário terá uma visão centralizada das encomendas e do histórico de alterações.
- Os pagamentos parciais e o saldo pendente ficarão vinculados à respectiva encomenda.
- Os materiais abaixo do nível mínimo poderão ser identificados com antecedência, apoiando a organização das compras.

## 1.5. Escopo da primeira versão

### Funcionalidades contempladas

- Cadastro, consulta, atualização e ativação/inativação de clientes.
- Cadastro e consulta de produtos personalizados.
- Registro de encomendas vinculadas a clientes, contendo prazo, itens, quantidades e especificações de personalização.
- Consulta dos dados e do andamento das encomendas.
- Fluxo de status com registro de histórico: `RECEBIDA`, `AGUARDANDO_MATERIAL`, `EM_PRODUCAO`, `PRONTA_PARA_ENTREGA`, `ENTREGUE` e `CANCELADA`.
- Registro de pagamentos parciais, cálculo do valor pago e do saldo pendente.
- Validação para impedir pagamentos acima do saldo e entrega com pagamento pendente.
- Cadastro de materiais, movimentações manuais de entrada e saída e consulta de materiais abaixo do estoque mínimo.

### Funcionalidades fora da primeira versão

- Interface web ou aplicativo mobile.
- Autenticação, login e controle de permissões por perfil.
- Integração automática com WhatsApp, Instagram ou outros canais.
- Emissão de notas fiscais.
- Cálculo automático da capacidade produtiva e distribuição de tarefas.
- Composição automática do consumo de materiais por produto.
- Reserva ou baixa automática de materiais ao iniciar a produção.
- Relatórios contábeis e cálculo completo de lucro por encomenda.

Esses itens poderão ser avaliados em versões futuras, após a confirmação das regras do negócio e das prioridades do proprietário.

## 1.6. Questões que precisam ser confirmadas com o proprietário

1. Quais dados do cliente são obrigatórios: nome, telefone, e-mail, CPF ou endereço?
2. Quem pode aprovar e alterar uma personalização depois que a produção começar?
3. Quais situações a equipe realmente utiliza para acompanhar uma encomenda?
4. É obrigatório receber um sinal para confirmar a encomenda? Existe percentual mínimo?
5. A entrega só pode ser liberada depois da quitação integral?
6. Como os materiais são medidos (unidade, metro, litro, quilograma etc.) e quem registra as entradas e saídas?
7. O estoque mínimo é definido pelo proprietário ou varia de acordo com o material/produto?
8. Quantas encomendas são abertas por mês e quantos usuários utilizarão o sistema simultaneamente?
9. É necessário anexar imagens, artes aprovadas ou comprovantes de pagamento na primeira versão?
10. Existe alguma política de privacidade, retenção de dados ou backup que precise ser atendida?

## 1.7. Critérios de sucesso da primeira versão

- Uma encomenda pode ser cadastrada com seus itens e respectivas personalizações.
- Cada mudança de status fica registrada no histórico.
- O valor total, o valor recebido e o saldo pendente são calculados corretamente.
- O sistema rejeita pagamentos superiores ao saldo e tentativas de entrega com valor pendente.
- Materiais abaixo do estoque mínimo aparecem em uma consulta específica.

---

# Etapa 2 — Modelagem, entidades e arquitetura

## 2.1. Arquitetura escolhida

Foi escolhida a arquitetura **monolítica modular em camadas**.

A aplicação será implantada como um único sistema e utilizará um banco de dados relacional. Essa abordagem reduz a complexidade operacional para uma pequena empresa e para uma equipe acadêmica, mantendo os módulos de negócio separados e facilitando a manutenção e a evolução do código.

A organização segue o padrão do projeto de apoio do professor: cada módulo de negócio possui as camadas `controller`, `dto`, `entity`, `mapper`, `repository` e `service`.

### Responsabilidade das camadas

| Camada | Responsabilidade |
|---|---|
| `controller` | Receber requisições HTTP e encaminhar as operações aos serviços. |
| `dto` | Definir os dados aceitos nas requisições e enviados nas respostas. |
| `entity` | Representar as entidades do domínio, seus atributos, relacionamentos e comportamentos. |
| `mapper` | Converter entidades em objetos de resposta e vice-versa, quando necessário. |
| `repository` | Realizar o acesso e a persistência dos dados por meio do Spring Data JPA. |
| `service` | Executar os casos de uso e as regras de negócio. |

## 2.2. Organização dos pacotes

A estrutura principal do código é organizada da seguinte forma:

```text
src/main/java/br/edu/uniesp/assistencia/
├── config/
│   └── exception/                 # tratamento global de exceções
├── internal/
│   ├── cliente/
│   │   ├── controller/
│   │   ├── dto/
│   │   ├── entity/
│   │   ├── mapper/
│   │   ├── repository/
│   │   └── service/
│   ├── produto/
│   │   ├── controller/
│   │   ├── dto/
│   │   ├── entity/
│   │   ├── mapper/
│   │   ├── repository/
│   │   └── service/
│   ├── material/
│   │   ├── controller/
│   │   ├── dto/
│   │   ├── entity/
│   │   ├── mapper/
│   │   ├── repository/
│   │   └── service/
│   └── encomenda/
│       ├── controller/
│       ├── dto/
│       ├── entity/
│       ├── mapper/
│       ├── repository/
│       └── service/
└── shared/
    └── exception/                 # exceções compartilhadas
```

## 2.3. Entidades, atributos e tipos

| Entidade | Atributos principais | Relacionamentos |
|---|---|---|
| `ClienteEntity` | `id: Long`, `nome: String`, `email: String`, `telefone: String`, `ativo: boolean` | Um cliente pode possuir várias encomendas. |
| `ProdutoEntity` | `id: Long`, `nome: String`, `descricao: String`, `precoBase: BigDecimal`, `ativo: boolean` | Um produto pode aparecer em vários itens de encomenda. |
| `MaterialEntity` | `id: Long`, `nome: String`, `unidadeMedida: String`, `estoqueAtual: BigDecimal`, `estoqueMinimo: BigDecimal`, `ativo: boolean` | Um material pode possuir várias movimentações de estoque. |
| `MovimentacaoEstoqueEntity` | `id: Long`, `tipo: TipoMovimentacao`, `quantidade: BigDecimal`, `motivo: String`, `criadoEm: LocalDateTime` | Cada movimentação pertence a um material. |
| `EncomendaEntity` | `id: Long`, `criadaEm: LocalDateTime`, `prazoEntrega: LocalDate`, `observacao: String`, `status: StatusEncomenda` | Cada encomenda pertence a um cliente e possui itens, pagamentos e históricos. |
| `ItemEncomendaEntity` | `id: Long`, `quantidade: Integer`, `especificacaoPersonalizacao: String`, `precoUnitario: BigDecimal` | Cada item pertence a uma encomenda e referencia um produto. |
| `PagamentoEntity` | `id: Long`, `valor: BigDecimal`, `formaPagamento: FormaPagamento`, `observacao: String`, `realizadoEm: LocalDateTime` | Cada pagamento pertence a uma encomenda. |
| `HistoricoStatusEntity` | `id: Long`, `statusAnterior: StatusEncomenda`, `novoStatus: StatusEncomenda`, `observacao: String`, `criadoEm: LocalDateTime` | Cada registro de histórico pertence a uma encomenda. |

Os tipos `StatusEncomenda`, `FormaPagamento` e `TipoMovimentacao` representam enumerações utilizadas pelo domínio para restringir os valores possíveis de status, forma de pagamento e tipo de movimentação.

## 2.4. Métodos modificadores e regras de domínio

As entidades evitam setters genéricos para mudanças que representam ações do negócio. Em vez disso, utilizam métodos com significado específico:

- `ClienteEntity`: `alterarDados`, `ativar` e `inativar`.
- `ProdutoEntity`: `alterarDados`, `ativar` e `inativar`.
- `MaterialEntity`: `alterarDados`, `registrarMovimentacao`, `ativar`, `inativar` e `estaAbaixoDoMinimo`.
- `EncomendaEntity`: `adicionarItem`, `atualizarPrazoEObservacao`, `alterarStatus`, `adicionarPagamento`, `calcularValorTotal`, `calcularValorPago` e `calcularSaldoPendente`.
- `ItemEncomendaEntity`: `calcularSubtotal`.
- `MovimentacaoEstoqueEntity`, `PagamentoEntity` e `HistoricoStatusEntity`: métodos de associação para manter os vínculos com suas respectivas entidades principais.

### Regras de negócio principais

- O fluxo de status não permite transições inválidas.
- Uma saída de estoque não pode exceder a quantidade disponível.
- Um pagamento não pode ultrapassar o saldo pendente da encomenda.
- Uma encomenda não pode ser marcada como entregue enquanto houver saldo pendente.
- A criação da encomenda registra o primeiro evento no histórico de status.

## 2.5. Relacionamentos JPA e multiplicidades

| Relacionamento | Mapeamento JPA | Multiplicidade |
|---|---|---|
| Cliente — Encomenda | `@OneToMany` / `@ManyToOne` | Um cliente para zero ou muitas encomendas; cada encomenda possui um cliente. |
| Encomenda — ItemEncomenda | `@OneToMany` / `@ManyToOne` | Uma encomenda possui um ou muitos itens; cada item pertence a uma encomenda. |
| Produto — ItemEncomenda | `@OneToMany` / `@ManyToOne` | Um produto pode aparecer em zero ou muitos itens; cada item referencia um produto. |
| Encomenda — Pagamento | `@OneToMany` / `@ManyToOne` | Uma encomenda pode possuir zero ou muitos pagamentos; cada pagamento pertence a uma encomenda. |
| Encomenda — HistoricoStatus | `@OneToMany` / `@ManyToOne` | Uma encomenda possui um ou muitos registros de histórico; cada registro pertence a uma encomenda. |
| Material — MovimentacaoEstoque | `@OneToMany` / `@ManyToOne` | Um material pode possuir zero ou muitas movimentações; cada movimentação pertence a um material. |

A entidade `ItemEncomendaEntity` representa a associação entre encomenda e produto porque essa relação possui atributos próprios, como quantidade, personalização e preço praticado. Por isso, não é utilizado um `@ManyToMany` simples entre encomenda e produto.

## 2.6. Diagrama de classes UML

O diagrama abaixo representa as entidades, atributos, operações e relacionamentos principais. O arquivo-fonte do diagrama também está disponível na pasta `docs`.

![Diagrama de classes UML do Sistema de Gestão de Encomendas](diagrama-classes.png)

Arquivos do diagrama:

- `diagrama-classes.png` — imagem para visualização no GitHub.
- `diagrama-classes.svg` — versão vetorial.
- `diagrama-classes.puml` — fonte PlantUML para edição.
- `diagrama-classes.dot` — fonte Graphviz.

## 2.7. Justificativa das decisões de modelagem e escopo

O controle de estoque da primeira versão é realizado por movimentações manuais. O sistema não calcula automaticamente a quantidade de cada insumo consumida por produto, nem realiza reserva ou baixa automática de materiais ao iniciar a produção.

Essa decisão mantém o escopo implementável no período do projeto e evita definir regras de consumo e planejamento produtivo sem antes confirmar como a empresa trabalha.

---

# Etapa 3 — Planejamento, divisão de tarefas e GitHub

## 3.1. Funcionalidades prioritárias e dependências

A ordem sugerida de implementação é:

1. **Cadastros-base:** clientes e produtos, necessários para registrar encomendas.
2. **Encomendas:** criar, listar, consultar e atualizar prazo ou observação.
3. **Status e histórico:** acompanhar as etapas de produção e registrar as alterações.
4. **Pagamentos:** registrar sinais e parcelas, consultar valores e impedir entrega com saldo pendente.
5. **Materiais:** cadastrar materiais, registrar movimentações e consultar alertas de estoque.

### Dependências entre funcionalidades

- A encomenda depende do cadastro de cliente e produto.
- Pagamentos e histórico dependem de uma encomenda existente.
- As movimentações de estoque dependem de um material cadastrado.

## 3.2. Divisão sugerida de responsabilidades

A tabela apresenta uma sugestão para um grupo de quatro integrantes. Os nomes devem ser substituídos pelos nomes reais dos participantes e a divisão deve ser adaptada à quantidade de pessoas do grupo.

| Responsável | Branch sugerida | Responsabilidade e conteúdo para apresentação |
|---|---|---|
| Integrante 1 | `feature/clientes-produtos` | Cadastros, DTOs, validações, controllers, repositories e regras de ativação/inativação. |
| Integrante 2 | `feature/encomendas` | Criação e consulta de encomendas, itens, relacionamentos JPA e cálculo do valor total. |
| Integrante 3 | `feature/status-historico` | Fluxo de status, regras de transição e histórico de alterações. |
| Integrante 4 | `feature/pagamentos-materiais` | Pagamentos parciais, saldo, bloqueios de entrega, movimentações e alertas de estoque. |

Se o grupo tiver três integrantes, os papéis 3 e 4 podem ser reunidos. Se houver cinco ou mais integrantes, as atividades de materiais, testes, documentação e qualidade podem ser distribuídas separadamente.

**Todos os integrantes devem participar efetivamente, utilizar suas próprias contas e realizar commits próprios**, para que suas contribuições apareçam no histórico do GitHub.

## 3.3. O que é uma branch?

Uma branch é uma linha de desenvolvimento separada dentro do mesmo repositório. A branch `main` representa a linha principal do projeto. Cada integrante cria uma branch para desenvolver sua funcionalidade sem alterar diretamente a versão principal.

Quando a implementação estiver pronta, o integrante envia sua branch ao GitHub e abre um **Pull Request (PR)**. O Pull Request é uma solicitação para revisar e integrar as alterações à branch `main`.

## 3.4. Fluxo de trabalho com Git e GitHub

### Configurar a identificação do Git

Cada integrante deve configurar seu nome e e-mail uma vez em seu computador:

```bash
git config --global user.name "Seu Nome"
git config --global user.email "seu-email-do-github@example.com"
```

Utilize o e-mail associado à conta GitHub ou o endereço `noreply` disponibilizado nas configurações da conta.

### Clonar o repositório

```bash
git clone https://github.com/SEU-USUARIO/gestao-encomendas.git
cd gestao-encomendas
```

Substitua `SEU-USUARIO` pelo usuário ou organização responsável pelo repositório.

### Atualizar a branch principal e criar uma branch de funcionalidade

Antes de começar uma tarefa:

```bash
git switch main
git pull origin main
git switch -c feature/nome-da-funcionalidade
```

### Salvar e enviar as alterações

Depois de implementar e testar a funcionalidade:

```bash
git status
git add .
git commit -m "feat: descreve a funcionalidade implementada"
git push -u origin feature/nome-da-funcionalidade
```

### Abrir um Pull Request

1. Acesse o repositório no GitHub.
2. Clique em **Compare & pull request** (ou abra a aba **Pull requests** e crie um novo PR).
3. Confira se a base é `main` e a branch de comparação é a branch da funcionalidade.
4. Descreva o que foi implementado e, se possível, como foi testado.
5. Crie o Pull Request para revisão.
6. Após a revisão, integre a alteração à `main` pelo botão de merge, conforme combinado pela equipe.

Depois da integração, atualize a branch principal local antes da próxima tarefa:

```bash
git switch main
git pull origin main
```

A equipe deve evitar que todos trabalhem diretamente na `main`. O fluxo recomendado é cada integrante desenvolver em sua branch e integrar o trabalho por Pull Request.

## 3.5. Configuração inicial do repositório

Um integrante cria o repositório `gestao-encomendas` no GitHub. Caso o projeto já possua `README.md`, não é necessário gerar outro README durante a criação do repositório.

Na pasta principal do projeto, onde está o arquivo `pom.xml`, a configuração inicial pode ser feita com:

```bash
git init
git add .
git commit -m "chore: adiciona estrutura inicial do sistema"
git branch -M main
git remote add origin https://github.com/SEU-USUARIO/gestao-encomendas.git
git push -u origin main
```

Se o repositório remoto `origin` já estiver configurado, não execute novamente `git remote add origin`. Para conferir o endereço configurado, utilize `git remote -v`. Para corrigir um endereço existente, utilize:

```bash
git remote set-url origin https://github.com/SEU-USUARIO/gestao-encomendas.git
```

## 3.6. Acesso dos integrantes e evidência de participação

O responsável pelo repositório deve acessar **Settings > Collaborators** (ou **Collaborators and teams**) e convidar os demais integrantes pelo usuário GitHub. Cada pessoa precisa aceitar o convite para obter acesso.

Todos devem realizar commits com suas próprias contas. O dono do repositório não deve fazer todos os commits em nome do grupo. O histórico de commits e os Pull Requests ajudam a demonstrar a contribuição individual.

Exemplos de mensagens de commit:

- `feat: adiciona cadastro de clientes`
- `feat: implementa criação de encomendas`
- `feat: registra pagamentos parciais`
- `fix: bloqueia entrega com saldo pendente`
- `docs: atualiza documentação e diagrama UML`

Para a entrega da Etapa 3, cada integrante deve copiar o link da branch sob sua responsabilidade e enviá-lo ao professor, conforme solicitado. Exemplo:

```text
https://github.com/SEU-USUARIO/gestao-encomendas/tree/feature/encomendas
```

Se o professor exigir que o repositório seja público, essa configuração poderá ser realizada em **Settings > General > Change repository visibility > Public**. Não publique senhas, tokens ou dados pessoais reais.

---

# Roteiro integrado de apresentação

A apresentação deve explicar o problema do negócio, justificar a solução, demonstrar a modelagem e mostrar como a equipe organizou o desenvolvimento. A divisão abaixo é uma sugestão para quatro pessoas; adaptem os nomes e responsabilidades ao grupo real.

## Integrante 1 — Contexto e arquitetura

Apresentar o cenário da empresa, explicar por que a falta de informações centralizadas foi escolhida como problema prioritário, mostrar o escopo da primeira versão e justificar a arquitetura monolítica modular em camadas. Apresentar também a organização dos pacotes.

## Integrante 2 — Modelo de dados e encomendas

Apresentar o diagrama UML, explicar as entidades, os atributos e os relacionamentos JPA. Demonstrar os cadastros de cliente e produto e a criação de uma encomenda com itens e especificações de personalização.

## Integrante 3 — Produção e histórico

Explicar os status possíveis, as transições permitidas e o histórico cronológico. Demonstrar uma mudança de status e, se possível, uma tentativa de transição inválida para evidenciar a regra de domínio.

## Integrante 4 — Pagamentos e materiais

Demonstrar o registro de pagamentos parciais, o cálculo do saldo pendente e o bloqueio de entrega enquanto houver saldo. Apresentar também a movimentação de materiais e a consulta de itens abaixo do estoque mínimo.

## Demonstração ponta a ponta sugerida

1. Cadastrar um cliente.
2. Cadastrar um produto.
3. Criar uma encomenda com item e personalização.
4. Consultar os detalhes e apresentar o valor total.
5. Registrar um pagamento parcial e consultar o saldo restante.
6. Alterar o status para `EM_PRODUCAO` e consultar o histórico.
7. Tentar marcar a encomenda como `ENTREGUE` com saldo em aberto e mostrar que a API recusa a operação.
8. Registrar o pagamento restante, alterar o status para `PRONTA_PARA_ENTREGA` e depois para `ENTREGUE`.
9. Cadastrar um material, registrar entrada ou saída e consultar os materiais abaixo do estoque mínimo.

Todos os integrantes devem falar durante a apresentação e estar preparados para explicar as funcionalidades desenvolvidas, as decisões técnicas, sua contribuição individual e o funcionamento geral do sistema.

---

## Documentação complementar

As instruções técnicas de instalação, execução, configuração do banco de dados e relação de endpoints estão no arquivo [`README.md`](../README.md). O diagrama de classes está disponível nos formatos PNG, SVG, PlantUML e Graphviz nesta mesma pasta.
