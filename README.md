# Leque de Vagas

API REST acadêmica para vagas de tecnologia, empresas, pessoas e candidaturas, usando Java 21, Spring Boot e PostgreSQL.

## Equipe

| Frente | Responsável | Escopo |
| --- | --- | --- |
| 1 | João Lucas | Vagas e tecnologias |
| 2 | Weslly Santos | Empresas |
| 3 | Lucas Moreira | Pessoas e candidaturas |
| 4 | Lívio Rocha | Busca e estatísticas |

## Como rodar

1. Instale o JDK 21 e crie um banco PostgreSQL vazio no Supabase. No painel Connect, use a conexão Session pooler.
2. Copie `.env.example` para `.env` e preencha `DB_URL`, `DB_USERNAME` e `DB_PASSWORD`. Inclua `sslmode=require` na URL. Não envie `.env` ao Git.
3. Execute `./mvnw spring-boot:run` e acesse `http://localhost:8080`. As tabelas são criadas pelo Hibernate e `data.sql` carrega o catálogo inicial. Em reinicializações, registros iniciais removidos podem ser recriados.
4. Execute as requisições do arquivo `requisicoes.http` de cima para baixo, partindo de um banco novo. Execute os testes com `./mvnw test`.

## Rotas

| Método | Rota | Função |
| --- | --- | --- |
| GET | `/vagas?page=0&size=5&sort=id,asc` | Página de vagas (máximo 20) |
| GET, PUT, DELETE | `/vagas/{id}` | Consulta, alteração e exclusão |
| POST | `/vagas` | Criação de vaga |
| GET | `/vagas/busca` | Filtros opcionais `area`, `senioridade`, `aceitaIniciante`, `empresa` e `tecnologia` |
| GET | `/estatisticas` | Totais e agrupamentos por área, senioridade e empresa |
| GET, POST | `/empresas` | Listagem (filtro opcional `nome`) e criação |
| GET, PUT, DELETE | `/empresas/{slug}` | Consulta, alteração e exclusão |
| GET | `/empresas/{slug}/vagas` | Vagas da empresa |
| GET, POST | `/pessoas` | Listagem e criação de pessoas |
| GET, PUT, DELETE | `/pessoas/{id}` | Consulta, alteração e exclusão |
| GET, POST | `/pessoas/{id}/candidaturas` | Listagem e criação de candidatura |
| POST | `/pessoas/{id}/candidaturas/lote` | Criação transacional de candidaturas |
| DELETE | `/pessoas/{id}/candidaturas/{candidaturaId}` | Exclusão de candidatura |

## Mudanças de contrato e decisões

`GET /vagas` antes retornava uma lista; agora retorna um objeto com `conteudo`, `pagina`, `tamanho`, `totalElementos` e `totalPaginas`. Os campos de saída são DTOs. A busca aplica seus filtros no banco e usa `exists` para que vagas sem tecnologia não desapareçam quando esse filtro não é informado. As estatísticas retornam contagens agregadas sem carregar as vagas no Java.

Uma pessoa pode se candidatar a cada vaga uma vez. O lote é transacional: uma vaga inexistente ou duplicada invalida o lote inteiro. Excluir uma pessoa exclui suas candidaturas; excluir uma empresa ou vaga em uso retorna conflito. Os dados e relacionamentos ficam no banco.

```mermaid
flowchart LR
    Cliente --> Controller --> Service --> Repository --> PostgreSQL
```

| Consulta | Antes | Depois |
| --- | --- | --- |
| Busca por área | Todas as vagas para filtrar | Apenas as vagas encontradas |
| Estatísticas | Todas as vagas para contar | Nenhuma vaga; somente contagens |
