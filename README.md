# Leque de Vagas

API REST em Spring Boot para consultar vagas, empresas, candidaturas e os números do catálogo. Vagas e empresas usam PostgreSQL; pessoas e candidaturas ainda aguardam migração.

## Frentes da equipe

| Frente | Responsável | Escopo |
| --- | --- | --- |
| 1 — Vaga | João Lucas | Cadastro e consulta de vagas |
| 2 — Empresa | Weslly Santos | Empresas publicadoras de vagas |
| 3 — Pessoa e candidatura | Lucas Moreira | Pessoas e candidaturas |
| 4 — Busca e números | Lívio Rocha | Estatísticas do catálogo e revisão das entregas |

## Como executar

Requer Java 21 e Maven Wrapper.

```bash
sh mvnw spring-boot:run
```

A aplicação inicia em `http://localhost:8080`.

## Rotas disponíveis

| Método | Rota | Resposta |
| --- | --- | --- |
| `GET` | `/vagas` | Todas as vagas cadastradas |
| `GET` | `/vagas/{id}` | Uma vaga pelo identificador |
| `GET` | `/empresas` | Todas as empresas |
| `GET` | `/empresas/{slug}/vagas` | Vagas da empresa informada |
| `GET` | `/candidaturas` | Candidaturas cadastradas |
| `GET` | `/estatisticas` | Total de vagas, vagas para iniciantes e agrupamentos por área e senioridade |

Exemplo para consultar as estatísticas:

```bash
curl http://localhost:8080/estatisticas
```

## Como as classes se conectam

Cada rota começa em um controller. O controller recebe a requisição HTTP e chama o service correspondente. O service aplica a regra da funcionalidade e pede os dados ao repository. Os repositories de vagas e empresas consultam o banco; pessoas e candidaturas ainda usam dados em memória.

```mermaid
flowchart LR
    Client[Cliente HTTP] --> VagaController
    Client --> EmpresaController
    Client --> CandidaturaController
    Client --> EstatisticasController

    VagaController --> VagaService --> VagaRepository --> VagaDados[Lista de Vaga]
    EmpresaController --> EmpresaService --> EmpresaRepository --> EmpresaDados[Lista de Empresa]
    EmpresaService --> VagaService
    CandidaturaController --> CandidaturaService --> CandidaturaRepository --> CandidaturaDados[Lista de Candidatura]
    EstatisticasController --> EstatisticasService --> VagaRepository
```

| Camada | Classes | Responsabilidade |
| --- | --- | --- |
| Controller | `VagaController`, `EmpresaController`, `CandidaturaController`, `EstatisticasController` | Define as rotas e devolve a resposta HTTP. Não contém regra de negócio. |
| Service | `VagaService`, `EmpresaService`, `CandidaturaService`, `EstatisticasService` | Centraliza a lógica de cada funcionalidade e chama os repositories necessários. |
| Repository | `VagaRepository`, `EmpresaRepository`, `CandidaturaRepository` | Mantém e consulta os dados em memória. |
| Model | `Vaga`, `Empresa`, `Pessoa`, `Candidatura`, `Estatisticas` | Representa os dados enviados e usados pela API. |

### Fluxo de estatísticas

`EstatisticasController` recebe `GET /estatisticas` e chama `EstatisticasService.calcular()`. O service usa consultas agregadas no banco para contar as vagas e agrupá-las por área, senioridade e empresa.

Essa dependência direta do `EstatisticasService` em `VagaRepository` é intencional: estatísticas são uma regra de negócio própria e não dependem de `VagaService`.

## Testes

```bash
sh mvnw test
```

`EstatisticasControllerTest` verifica o contrato HTTP de `GET /estatisticas` e os números derivados do catálogo em memória.

## Consultas da Frente 4 (em desenvolvimento)

`GET /vagas/busca` aceita os parâmetros opcionais `area`, `senioridade`, `aceitaIniciante`, `empresa` (slug) e `tecnologia`. Os filtros são aplicados no banco; quando nenhum é informado, retorna as vagas, inclusive as sem tecnologias. `GET /estatisticas` calcula os totais e agrupamentos por área, senioridade e empresa no banco.

| Rota | Antes | Agora |
| --- | --- | --- |
| Busca por área | Todas as vagas carregadas para filtrar | Apenas as vagas que correspondem aos filtros |
| Estatísticas | Todas as vagas carregadas para contar | Nenhuma vaga: apenas as contagens retornam |

Para configurar o PostgreSQL, copie `.env.example` para `.env` e preencha os dados de conexão. A aplicação cria as tabelas e executa `src/main/resources/data.sql` na inicialização. O arquivo `.env` não deve ser versionado. A carga repõe os registros iniciais ausentes quando a aplicação reinicia.

A frente de pessoas inclui cadastro, consulta, atualização, exclusão e validação de e-mail.
