# Sistema de Gestão de Encomendas Personalizadas

API REST em Java 21 e Spring Boot para centralizar clientes, catálogo de produtos, encomendas, pagamentos e movimentações de estoque de materiais.

> **Documentação acadêmica:** as três etapas do trabalho (compreensão do problema, modelagem/arquitetura e planejamento/GitHub) estão reunidas em [`docs/ETAPAS-1-2-3.md`](docs/ETAPAS-1-2-3.md).

## 1. Problema e objetivo

A empresa recebe pedidos por diferentes canais e sofre com alterações de personalização que não chegam à produção, prazos sem visão consolidada, dificuldade para acompanhar pagamentos e falta de visibilidade do estoque. A primeira versão centraliza o cadastro e o acompanhamento das encomendas, registra cada mudança de status, controla pagamentos parciais e mostra materiais abaixo do estoque mínimo.

## 2. Escopo da primeira versão

- Cadastro, consulta, atualização e ativação/inativação de clientes.
- Cadastro e consulta de produtos personalizados.
- Registro de encomendas com cliente, prazo, itens, quantidades e especificações de personalização.
- Fluxo de status com histórico: RECEBIDA, AGUARDANDO_MATERIAL, EM_PRODUCAO, PRONTA_PARA_ENTREGA, ENTREGUE e CANCELADA.
- Registro de pagamentos parciais, cálculo do valor pago e saldo pendente. O sistema impede pagamento acima do saldo e entrega com saldo pendente.
- Cadastro de materiais, entradas e saídas manuais de estoque e consulta dos materiais abaixo do mínimo.

**Fora da primeira versão:** autenticação e perfis de acesso, interface web, integração com WhatsApp/Instagram, emissão de nota fiscal, planejamento automático de capacidade produtiva, composição automática de consumo por produto e baixa automática de materiais ao iniciar a produção. Essas funcionalidades podem ser avaliadas em versões futuras.

## 3. Arquitetura e organização

Foi escolhida uma **arquitetura monolítica modular em camadas**. É adequada a uma equipe pequena e a um sistema de escopo acadêmico: simplifica execução e implantação, mantém um único banco relacional e separa cada contexto de negócio por módulo. Cada módulo segue o padrão adotado no projeto de apoio do professor:

```text
src/main/java/br/edu/uniesp/assistencia/
├── config/exception/             # tratamento global das exceções
├── internal/
│   ├── cliente/                  # controller, dto, entity, mapper, repository, service
│   ├── produto/                  # controller, dto, entity, mapper, repository, service
│   ├── material/                 # controller, dto, entity, mapper, repository, service
│   └── encomenda/                # controller, dto, entity, mapper, repository, service
└── shared/exception/             # exceções compartilhadas
```

**Responsabilidade das camadas:** Controller recebe HTTP; DTO define contratos de entrada/saída; Service executa regras de negócio; Entity representa o domínio e os relacionamentos JPA; Repository acessa o banco; Mapper converte entidade em resposta; `config` e `shared` concentram tratamento e exceções.

## 4. Tecnologias

- Java 21
- Spring Boot 4.1.1
- Spring Web MVC, Spring Data JPA e Jakarta Validation
- H2 em memória para execução local rápida
- PostgreSQL 17 via Docker Compose para execução com banco relacional persistente
- Maven Wrapper
- Lombok

## 5. Como executar no IntelliJ IDEA

### Pré-requisitos

- JDK 21 instalado e configurado no IntelliJ.
- IntelliJ IDEA com suporte a Maven.
- Docker Desktop somente se quiser executar com PostgreSQL.

### Opção A — execução local (mais simples para a demonstração)

1. Extraia o ZIP.
2. Abra a pasta `gestao-encomendas` no IntelliJ (`File > Open`).
3. Aguarde o IntelliJ importar o projeto Maven.
4. Confirme em `File > Project Structure > Project SDK` que está usando Java 21.
5. Execute `src/main/java/br/edu/uniesp/assistencia/EncomendasApplication.java` pelo botão verde ao lado de `main`.
6. A API ficará disponível em `http://localhost:8080`.
7. O H2 Console ficará em `http://localhost:8080/h2-console` com JDBC URL `jdbc:h2:mem:encomendasdb`, usuário `sa` e senha em branco.

O perfil `local` usa banco em memória: os dados são apagados ao encerrar a aplicação. Isso é intencional para facilitar testes e demonstrações.

### Opção B — PostgreSQL persistente com Docker

Na pasta do projeto, execute:

```bash
docker compose -f docker/docker-compose.yml up -d
```

Depois, inicie a aplicação com o perfil `docker`:

**Windows PowerShell:**
```powershell
$env:SPRING_PROFILES_ACTIVE="docker"
.\mvnw.cmd spring-boot:run
```

**Linux/macOS:**
```bash
SPRING_PROFILES_ACTIVE=docker ./mvnw spring-boot:run
```

Credenciais padrão locais: banco `encomendas`, usuário `postgres`, senha `123456`, porta `5432`. Altere essas credenciais antes de qualquer uso fora de ambiente de aula.

### Executar testes e empacotar

**Windows:** `.\mvnw.cmd test`.

**Linux/macOS:** `./mvnw test`

Para gerar o JAR: `./mvnw package` ou `./mvnw.cmd package`.

## 6. Endpoints da API

A aplicação não inclui Swagger nesta versão. Os endpoints podem ser testados pelo Postman, Insomnia ou `curl`.

| Método | Rota | Uso |
|---|---|---|
| POST | `/clientes` | Cadastrar cliente |
| GET | `/clientes` | Listar clientes (paginado) |
| GET | `/clientes/{id}` | Consultar cliente |
| PATCH | `/clientes/{id}` | Atualizar dados |
| PATCH | `/clientes/{id}/inativar` | Inativar cliente |
| PATCH | `/clientes/{id}/ativar` | Reativar cliente |
| POST | `/produtos` | Cadastrar produto |
| GET | `/produtos` | Listar produtos |
| GET | `/produtos/{id}` | Consultar produto |
| PATCH | `/produtos/{id}` | Atualizar produto |
| PATCH | `/produtos/{id}/inativar` | Inativar produto |
| POST | `/materiais` | Cadastrar material |
| GET | `/materiais` | Listar materiais |
| GET | `/materiais/alertas` | Listar materiais abaixo do mínimo |
| POST | `/materiais/{id}/movimentacoes` | Registrar entrada/saída |
| GET | `/materiais/{id}/movimentacoes` | Consultar movimentações |
| POST | `/encomendas` | Criar encomenda com itens |
| GET | `/encomendas` | Listar encomendas (paginado) |
| GET | `/encomendas/{id}` | Consultar detalhes e valores |
| PATCH | `/encomendas/{id}` | Alterar prazo e observação |
| PATCH | `/encomendas/{id}/status` | Alterar status com histórico |
| POST | `/encomendas/{id}/pagamentos` | Registrar pagamento parcial/total |
| GET | `/encomendas/{id}/pagamentos` | Consultar pagamentos |
| GET | `/encomendas/{id}/historico` | Consultar histórico de status |

## 7. Exemplos rápidos de requisição

### Cadastrar cliente

```http
POST http://localhost:8080/clientes
Content-Type: application/json

{
  "nome": "Mariana Alves",
  "email": "mariana@email.com",
  "telefone": "83999990000"
}
```

### Cadastrar produto

```http
POST http://localhost:8080/produtos
Content-Type: application/json

{
  "nome": "Caneca personalizada",
  "descricao": "Caneca de cerâmica com arte enviada pelo cliente",
  "precoBase": 35.00
}
```

### Criar encomenda

```http
POST http://localhost:8080/encomendas
Content-Type: application/json

{
  "clienteId": 1,
  "prazoEntrega": "2027-01-15",
  "observacao": "Confirmar arte antes de iniciar a produção",
  "itens": [
    {
      "produtoId": 1,
      "quantidade": 10,
      "especificacaoPersonalizacao": "Nome em dourado; arte aprovada pelo cliente",
      "precoUnitario": 32.50
    }
  ]
}
```

### Registrar pagamento parcial

```http
POST http://localhost:8080/encomendas/1/pagamentos
Content-Type: application/json

{
  "valor": 100.00,
  "formaPagamento": "PIX",
  "observacao": "Sinal de 30%"
}
```

### Atualizar status

```http
PATCH http://localhost:8080/encomendas/1/status
Content-Type: application/json

{
  "status": "EM_PRODUCAO",
  "observacao": "Arte aprovada e materiais conferidos"
}
```

## 8. Diagrama UML

O arquivo-fonte do diagrama está em `docs/diagrama-classes.puml` e a versão SVG em `docs/diagrama-classes.svg`.

## 9. Documentação acadêmica

As três etapas do trabalho estão reunidas em um único documento: [`docs/ETAPAS-1-2-3.md`](docs/ETAPAS-1-2-3.md). O diagrama UML em imagem e seus arquivos-fonte permanecem na pasta `docs/`.

## 10. Observações importantes

Este é um projeto acadêmico inicial, não um sistema pronto para operação comercial. Antes de uso real seriam necessários, entre outros pontos, autenticação/autorização, auditoria de alterações de personalização, política de backup, migrações versionadas, testes automatizados mais abrangentes e revisão de segurança. A base e a organização de pastas foram construídas para acompanhar o material de apoio do professor.
