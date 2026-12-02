# Etapa 3 — Planejamento, divisão de tarefas e GitHub

## 1. Ordem sugerida de implementação

1. **Cadastros-base:** clientes e produtos (pré-requisitos para encomendas).
2. **Encomendas:** criar/listar/consultar e editar prazo/observação.
3. **Status e histórico:** acompanhar o fluxo da produção.
4. **Pagamentos:** registrar sinal/parcela, consultar valores e impedir entrega com saldo.
5. **Materiais:** cadastrar, movimentar estoque e consultar alertas.

Dependências: encomenda depende de cliente e produto; pagamento e histórico dependem de encomenda; movimentação depende de material.

## 2. Divisão sugerida entre integrantes

Ajustem os papéis aos nomes reais e à quantidade de pessoas. Cada pessoa deve entender também o fluxo geral, não apenas seu arquivo.

| Responsável | Entrega/branch sugerida | O que deve explicar na apresentação |
|---|---|---|
| Integrante 1 | `feature/clientes-produtos` | cadastros, DTOs, validações, controllers, repositories e regra de inativação |
| Integrante 2 | `feature/encomendas` | criação da encomenda, itens, relacionamentos JPA e cálculo do valor total |
| Integrante 3 | `feature/status-historico` | máquina de estados, regras de transição e trilha de histórico |
| Integrante 4 | `feature/pagamentos-materiais` | pagamentos parciais, saldo, bloqueios e movimentação/alerta de estoque |

Se o grupo tiver 3 integrantes, una os papéis 3 e 4. Se tiver 5 ou mais, divida materiais/testes/documentação e qualidade entre eles. **Todos devem fazer commits com suas próprias contas**, para que a participação apareça no histórico do GitHub.

## 3. O que é uma branch?

Uma branch é uma linha de trabalho separada dentro do mesmo repositório. Pense na `main` como a versão principal e estável. Cada integrante cria uma branch para desenvolver sem misturar o trabalho diretamente na `main`. Quando termina, abre um **Pull Request (PR)**, que é um pedido para revisar e integrar suas alterações à `main`.

## 4. Fluxo de trabalho recomendado

Cada integrante deve configurar seu nome e e-mail de Git (uma vez):

```bash
git config --global user.name "Seu Nome"
git config --global user.email "seu-email-do-github@example.com"
```

Clonar o repositório:

```bash
git clone https://github.com/SEU-USUARIO/gestao-encomendas.git
cd gestao-encomendas
```

Antes de começar uma tarefa:

```bash
git switch main
git pull origin main
git switch -c feature/nome-da-funcionalidade
```

Depois de editar e testar:

```bash
git status
git add .
git commit -m "feat: implementa cadastro de encomendas"
git push -u origin feature/nome-da-funcionalidade
```

No GitHub, abra o repositório, clique em **Compare & pull request**, confira que a base é `main` e que a comparação é a branch da funcionalidade, escreva o resumo e crie o PR. Após revisão e aprovação, clique em **Merge pull request**. Atualize sua `main` local antes da próxima tarefa:

```bash
git switch main
git pull origin main
```

**Atenção:** não trabalhem todos editando e enviando arquivos diretamente para `main`. Criem branches próprias para cada funcionalidade, façam commits individuais e integrem via PR.

## 5. Como criar o repositório e enviar a versão inicial

1. Um integrante cria no GitHub um repositório público ou privado chamado `gestao-encomendas` (sem marcar para gerar README, pois o ZIP já contém um).
2. Extraia o ZIP e abra o terminal na pasta onde está `pom.xml`.
3. Execute:

```bash
git init
git add .
git commit -m "chore: adiciona estrutura inicial do sistema"
git branch -M main
git remote add origin https://github.com/SEU-USUARIO/gestao-encomendas.git
git push -u origin main
```

4. Em **Settings > Collaborators** (ou **Collaborators and teams**), convide os demais integrantes pelo usuário GitHub deles. Eles precisam aceitar o convite.
5. Cada integrante clona o repositório e trabalha em sua branch, com commits próprios.
6. Para a entrega da Etapa 3, cada integrante copia o link da própria branch (ex.: `https://github.com/SEU-USUARIO/gestao-encomendas/tree/feature/encomendas`) e envia ao professor, conforme solicitado.

Se o professor exigir repositório público, configure `Settings > General > Change repository visibility > Public`. Não publique dados pessoais, senhas ou credenciais reais.

## 6. Commits: os outros integrantes também precisam comitar?

**Sim.** Cada pessoa deve fazer commits com a própria conta GitHub. O dono do repositório não deve fazer todos os commits em nome do grupo. A evidência de participação fica no histórico de commits e nos Pull Requests. Os membros precisam ter permissão de escrita no repositório.

Exemplos de mensagens:

- `feat: adiciona cadastro de clientes`
- `feat: implementa criação de encomendas`
- `feat: registra pagamentos parciais`
- `fix: bloqueia entrega com saldo pendente`
- `docs: atualiza diagrama e instruções`

## 7. Roteiro de apresentação e demonstração

**Integrante 1 — Contexto e arquitetura:** explicar o problema, prioridade escolhida, escopo da primeira versão, monólito modular em camadas e organização de pacotes.

**Integrante 2 — Modelo e encomendas:** mostrar o diagrama UML, entidades, `@ManyToOne`/`@OneToMany`, cadastro de cliente/produto e criação de uma encomenda com especificações.

**Integrante 3 — Produção e histórico:** demonstrar transições de status, histórico cronológico e uma tentativa de transição inválida para mostrar a regra de domínio.

**Integrante 4 — Financeiro e materiais:** registrar pagamentos parciais, exibir o saldo, tentar entregar com saldo pendente, registrar entrada/saída de material e consultar alertas.

### Fluxo de demonstração ponta a ponta

1. Cadastrar cliente.
2. Cadastrar produto.
3. Criar encomenda com item e personalização.
4. Consultar os detalhes e mostrar o total.
5. Registrar um pagamento parcial e consultar saldo restante.
6. Alterar status para `EM_PRODUCAO` e consultar histórico.
7. Tentar marcar como `ENTREGUE` com saldo em aberto (a API deve recusar).
8. Registrar o restante do pagamento, mudar para `PRONTA_PARA_ENTREGA` e então `ENTREGUE`.
9. Criar material com estoque baixo, registrar entrada/saída e mostrar `/materiais/alertas`.

**Todos os integrantes** devem falar, explicar sua contribuição, as decisões e pelo menos uma classe ou endpoint pelo qual foram responsáveis. Não basta apenas estar no repositório.
