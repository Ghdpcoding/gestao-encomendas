# Etapa 1 — Compreensão do problema e proposta

## 1. Problema prioritário

A prioridade é a **falta de uma fonte única e atualizada sobre cada encomenda**, com especial atenção a alterações de personalização, prazo e estado de produção. Essa falha conecta os principais prejuízos relatados: produção com informação antiga, atrasos, atendimento sem resposta confiável e dificuldade para conferir pagamento antes da entrega.

## 2. Solução proposta

Desenvolver uma API REST centralizada para registrar clientes, produtos, encomendas, itens e detalhes de personalização. Cada mudança de status ficará registrada em histórico. O mesmo cadastro de encomenda apresentará prazo, valor total, pagamentos recebidos e saldo pendente. Um módulo simples de materiais registrará entradas e saídas e apontará itens abaixo do estoque mínimo.

## 3. Como melhora o negócio

- A produção consulta os dados atuais da encomenda em um único lugar.
- O atendimento consulta status e prazo sem procurar conversas antigas.
- O proprietário acompanha encomendas em andamento e histórico de mudanças.
- Pagamentos parciais e saldo pendente ficam vinculados à encomenda.
- Materiais abaixo do mínimo podem ser identificados antes de uma nova compra/produção.

## 4. Escopo da primeira versão

**Dentro:** clientes, produtos, encomendas e seus itens, especificações de personalização, prazo de entrega, fluxo de status com histórico, pagamentos parciais e saldo, materiais com movimentações manuais e alerta de estoque mínimo.

**Fora:** interface web/mobile, login e permissões, integração com redes sociais/WhatsApp, emissão fiscal, cálculo automático da capacidade produtiva, composição detalhada de insumos por produto, reserva/baixa automática de materiais e relatórios contábeis/lucro.

## 5. Perguntas para o proprietário

1. Quais dados do cliente são obrigatórios (nome, telefone, e-mail, CPF ou endereço)?
2. Quem pode aprovar e alterar uma personalização depois de a produção começar?
3. Quais estados reais a equipe usa para acompanhar um pedido?
4. É obrigatório receber sinal para confirmar uma encomenda? Existe percentual mínimo?
5. A entrega só pode ser liberada após quitação integral?
6. Como são medidos os materiais (unidade, metro, litro, kg) e quem registra entradas/saídas?
7. O estoque mínimo é definido pelo proprietário ou por produto?
8. Quantas encomendas são abertas por mês e quantos usuários usarão o sistema ao mesmo tempo?
9. É necessário anexar imagem, arte aprovada ou comprovante de pagamento na primeira versão?
10. Há alguma política de privacidade, retenção ou backup que a empresa já precisa seguir?

## 6. Critérios de sucesso para a primeira versão

- Uma encomenda pode ser cadastrada com todos os itens e personalizações.
- A mudança de status aparece no histórico.
- O valor total, valor recebido e saldo pendente são calculados corretamente.
- O sistema rejeita pagamentos superiores ao saldo e entrega com valor pendente.
- Materiais abaixo do nível mínimo aparecem em uma consulta própria.
