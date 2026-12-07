# API REST — Simulado comentado | Guia de adaptação para a prova

Este projeto de estudo mantém as operações do simulado de reservas. Os comentários explicam as camadas, anotações e regras. Na prova, siga o enunciado real: não implemente reservas ou regras de horário se não forem solicitadas. Use o material apenas conforme as regras de consulta da avaliação.

## 1. Preparar o computador (Windows / VS Code)

Instale, se ainda não estiver instalado:
- JDK 17 (JDK 21 também pode executar este projeto configurado para Java 17).
- Apache Maven 3.9+, Git, PostgreSQL e pgAdmin 4.
- Extensões do VS Code: Extension Pack for Java, Spring Boot Extension Pack, REST Client.

Extraia o ZIP, abra VS Code > File > Open Folder e selecione a pasta que contém **pom.xml**. Abra Terminal > New Terminal (PowerShell). Confira:

```powershell
java -version
mvn -version
git --version
Get-ChildItem
```

Se Maven não for reconhecido, instale-o e adicione a pasta bin ao PATH, depois reabra o VS Code. O projeto não contém mvnw, portanto utilize mvn. Na primeira execução Maven baixa dependências (precisa de internet ou cache prévio).

## 2. Criar o banco PostgreSQL (antes de rodar)

1. Abra pgAdmin 4.
2. Em Servers > PostgreSQL, conecte usando a senha escolhida na instalação.
3. Clique com botão direito em Databases > Create > Database.
4. Database: **reservas**. Owner: postgres. Clique Save.
5. Alternativamente, abra Query Tool conectado ao banco postgres e execute, fora de uma transação:
   ```sql
   CREATE DATABASE reservas;
   ```
6. Confirme em src/main/resources/application.properties:
   - URL jdbc:postgresql://localhost:5432/reservas
   - DB_USER: postgres (ou seu usuário próprio)
   - DB_PASSWORD: informe sua senha local por variável de ambiente.
7. No mesmo PowerShell onde rodará Maven:
   ```powershell
   $env:DB_URL = "jdbc:postgresql://localhost:5432/reservas"
   $env:DB_USER = "postgres"
   $env:DB_PASSWORD = "COLOQUE_SUA_SENHA_AQUI"
   ```
   Não confunda senha do PostgreSQL com avaliador/senai123 da API. As variáveis valem apenas para a sessão do terminal. Não grave a senha real no Git.

O Flyway executa automaticamente V1__criar_tabela_salas.sql e V2__criar_tabela_reservas.sql. A primeira cria a tabela pai, a segunda a filha. Hibernate está com ddl-auto=none: não cria tabelas.

**Use um banco novo para esta cópia comentada** se já rodou o simulado original, pois editar migrations já executadas pode mudar os checksums do Flyway. Para um novo tema, crie outro banco vazio (ex.: prova_api), ajuste DB_URL e use novas migrations coerentes. Em banco existente e importante, não apague dados nem altere migrations aplicadas; crie a próxima versão (V3 etc.).

## 3. Rodar e verificar

Na pasta do pom.xml, após configurar as variáveis:

```powershell
mvn clean compile
mvn spring-boot:run
```

Aguarde Started ReservasApplication e Tomcat started na porta 8080. Deixe esse terminal aberto; Ctrl+C para parar. Abra http://localhost:8080/status no navegador. Deve aparecer:
```json
{"status":"online"}
```

Se quiser gerar o JAR:
```powershell
mvn clean package
java -jar target/reservas-salas-0.0.1-SNAPSHOT.jar
```
Pare a execução anterior antes de abrir outra.

## 4. Testar a API com REST Client ou Postman

Abra **requests.http** no VS Code e clique em Send Request acima de cada requisição, na ordem. O arquivo contém exemplos de sucesso e de erro. Em Postman: escolha método e URL, em Authorization selecione Basic Auth, usuário **avaliador**, senha **senai123**; no Body > raw > JSON para POST/PUT. Conteúdo JSON deve ter Content-Type application/json. Credenciais são demonstrativas, não use em produção.

Exemplo de cadastro no Postman: POST http://localhost:8080/salas
```json
{"nome":"Sala A","localizacao":"Bloco A","capacidade":12,"ativa":true}
```
Esperado: HTTP 201, cabeçalho Location e JSON com id. Use o ID realmente retornado (não presuma que seja 1) nas outras requisições. GET /salas lista os registros; GET /salas/ID consulta um deles. Para reservas, veja os JSONs do requests.http e use o ID da sala existente.

| Método | Rota | Esperado |
|---|---|---|
| GET | /status | 200 público |
| POST | /salas | 201 |
| GET | /salas | 200 |
| GET | /salas/{id} | 200 ou 404 |
| POST | /reservas | 201 |
| GET | /reservas | 200 |
| GET | /reservas?salaId=1&status=AGENDADA | 200 |
| GET | /reservas/{id} | 200 ou 404 |
| PUT | /reservas/{id} | 200 |
| PATCH | /reservas/{id}/cancelamento | 200 |

Sem login: 401; JSON inválido: 400; não encontrado: 404; conflito: 409; regra de negócio violada: 422. Se o novo enunciado pedir DELETE, implemente-o especificamente (o simulado só possui cancelamento PATCH).

## 5. Ver os dados no PostgreSQL

No pgAdmin, expanda Databases > reservas > Schemas > public > Tables, clique Refresh se não aparecerem. Botão direito na tabela > View/Edit Data > All Rows. Ou abra Query Tool no banco reservas:

```sql
SELECT * FROM salas;
SELECT * FROM reservas;
SELECT * FROM flyway_schema_history ORDER BY installed_rank;
SELECT r.id, r.responsavel, s.nome
FROM reservas r JOIN salas s ON r.sala_id = s.id;
```

Após POST/PUT/PATCH, execute novamente SELECT para comprovar persistência. Não execute DELETE ou DROP em banco com dados importantes. Para repetir testes, use um banco de treino separado e ajuste os IDs.

## 6. Entender as camadas (o caminho de uma requisição)

Todos os Java estão em src/main/java/br/com/senai/reservas/.

| Pasta / arquivo | Para que serve | O que trocar na prova |
|---|---|---|
| ReservasApplication.java | Inicia a API | Pode manter o pacote original |
| model/ | Entidades JPA e enum | Atributos, tipos, tabela e relacionamento |
| dto/*RequestDTO | Entrada JSON e validação | Campos obrigatórios e anotações |
| dto/*ResponseDTO | Saída JSON | Campos retornados e conversão de entidade |
| repository/ | CRUD e consultas | Tipo da entidade, filtros e consultas JPQL |
| service/ | Regras de negócio | if, validações, conversões, status |
| controller/ | Rotas HTTP | URL, parâmetros, métodos, status HTTP |
| exception/ | Respostas de erros | Reaproveite conforme o enunciado |
| config/SecurityConfig.java | Basic Auth | Rota pública, usuário, senha exigidos |
| src/main/resources/db/migration/ | SQL do banco | Tabela, colunas, constraints, FK |
| application.properties | Configuração | Banco e porta |
| pom.xml | Dependências Maven | Mantenha se as tecnologias forem iguais |
| requests.http | Testes HTTP | URLs, JSON, dados e credenciais |

Fluxo: Cliente → Controller (@Valid) → Service (regras) → Repository → PostgreSQL. Na volta, Entity → ResponseDTO → JSON. Security intercepta antes do controller, GlobalExceptionHandler trata exceções dos controllers.

## 7. Como adaptar para um tema completamente diferente

Exemplo hipotético: API de produtos com categoria (não é previsão da prova).
1. Leia o enunciado e marque entidades, atributos/tipos, relacionamento, endpoints, regras e respostas. Não copie tudo sem necessidade.
2. Se só existir uma entidade, use Sala como referência simples; crie a nova classe Produto, DTOs, Repository, Service, Controller e uma migration. Não mantenha funcionalidades de Reserva se não forem pedidas.
3. Se houver duas entidades (Categoria e Produto), use Sala como pai e Reserva como filha. Categoria primeiro no SQL; Produto depois com categoria_id. No Java use @ManyToOne e @JoinColumn(name="categoria_id"). DTO de entrada recebe categoriaId; service busca categoria pelo ID.
4. Crie um banco vazio para a prova e ajuste DB_URL. Reescreva V1/V2 conforme as tabelas necessárias (antes de rodar).
5. Crie model/Produto.java: @Entity, @Table(name="produtos"), id Long com @Id e @GeneratedValue, campos do enunciado, getters e setters.
6. Crie DTO Request e Response. Request recebe apenas o que cliente pode informar; Response contém id e campos exigidos. Faça o método estático de(...) converter entidade para resposta.
7. Repository: interface ProdutoRepository extends JpaRepository<Produto, Long>. Já tem save, findAll, findById, deleteById; não precisa escrever SQL de CRUD.
8. Service: injete repository pelo construtor; no cadastro instancie a entidade, copie campos, valide regras e salve. Para atualizar, primeiro busque por ID e altere os campos; não crie novo ID. Para listar, converta cada entidade em DTO. Para excluir, busque antes de excluir, se solicitado.
9. Controller: @RestController, @RequestMapping("/produtos"), injete service. POST usa @RequestBody @Valid; GET por ID usa @PathVariable; filtros opcionais usam @RequestParam(required=false). Para POST use ResponseEntity.created(URI.create("/produtos/" + id)).body(dto).
10. Ajuste as regras do Service. Não reutilize verificação de datas, cancelamento ou capacidade sem enunciado correspondente.
11. Ajuste segurança e exceções conforme a prova, e escreva os testes em requests.http.
12. Remova as classes antigas de salas/reservas somente quando não forem necessárias e retire imports/referências delas. Mantenha as classes novas dentro dos subpacotes do ponto de entrada.
13. Compile, rode, teste e confira PostgreSQL. Depois publique.

### Tipos úteis
| Java | PostgreSQL | Validação típica |
|---|---|---|
| Long | BIGINT / BIGSERIAL (id) | @NotNull para FK |
| String | VARCHAR(n) | @NotBlank |
| Integer | INTEGER | @NotNull, @Positive |
| BigDecimal | NUMERIC(10,2) | @NotNull, @Positive |
| Boolean | BOOLEAN | @NotNull se obrigatório |
| LocalDate | DATE | @NotNull |
| LocalDateTime | TIMESTAMP | @NotNull |
| Enum | VARCHAR(n) | @Enumerated(EnumType.STRING) |

### CRUD básico: mapa para não esquecer
- CREATE: new Entidade → setters → repository.save → DTO → 201
- READ: repository.findAll() ou findById(id).orElseThrow(...) → 200
- UPDATE: buscar entidade existente → setters → repository.save → 200
- DELETE (somente se pedido): buscar entidade → repository.delete(entidade) → ResponseEntity.noContent().build() (204; sem corpo). Restrições de FK precisam ser respeitadas.
- PATCH: modifica somente os campos solicitados, por exemplo status.
- Filtros: findByNome(String nome), findByStatus(Status status) etc. devem corresponder exatamente às propriedades Java.

## 8. GitHub: pegar código e enviar entrega

### A. Se receber um ZIP
Extraia e abra a pasta do pom.xml. Não envie apenas o ZIP: envie a estrutura do projeto.

### B. Se receber link de um repositório
No GitHub, clique Code > HTTPS > copie o link. No terminal, na pasta onde quer salvar:

```powershell
git clone https://github.com/USUARIO/REPOSITORIO.git
cd REPOSITORIO
code .
```

Alternativa: Code > Download ZIP, extraia e abra. Se clonar, o origin aponta para o repositorio original. Não envie modificações ao repositório de outra pessoa; crie seu próprio destino conforme instruções do professor.

### C. Subir para seu próprio repositório
1. Acesse github.com, entre na conta, clique + > New repository.
2. Escolha o nome (ex.: prova-api), visibilidade conforme professor, clique Create repository. Para projeto já existente, não inicialize com README, licença ou gitignore.
3. Copie a URL HTTPS do repositório criado.
4. No terminal do VS Code na pasta do pom.xml, confira git status e não inclua senhas, .env, dumps ou target/.
5. Se git ainda não estiver configurado: 
   ```powershell
   git config --global user.name "Seu Nome"
   git config --global user.email "seu-email@example.com"
   ```
6. Para projeto vindo de ZIP:
   ```powershell
   git init
   git add .
   git status
   git commit -m "Entrega da API REST"
   git branch -M main
   git remote add origin https://github.com/SEU-USUARIO/SEU-REPOSITORIO.git
   git push -u origin main
   ```
   Se veio de clone, confira git remote -v e use git remote set-url origin URL_DO_SEU_REPOSITORIO em vez de remote add. Não comite senhas nem envie para o origin do professor por engano. Se pedir autorização, faça login do GitHub pelo navegador/Git Credential Manager (senha comum da conta não autentica push HTTPS).
7. Atualize a página do repositório e confira se pom.xml, src, README.md e requests.http aparecem. Copie a URL da página e entregue ao professor.
8. Para alterações posteriores:
   ```powershell
   git add .
   git commit -m "Ajustes da API"
   git push
   ```

Para baixar atualizações de seu repositório já clonado: git pull (antes, salve ou comite mudanças locais). Se push for rejeitado porque o remoto tem commits, não use force push; integre mudanças ou crie repositório vazio e confira o destino.

## 9. Erros comuns

| Erro | Solução |
|---|---|
| mvn não reconhecido | Instalar Maven, PATH, reabrir terminal |
| invalid target release | Ver mvn -version e JAVA_HOME; use JDK 17+ |
| Connection refused 5432 | Inicie serviço PostgreSQL; confira porta |
| database does not exist | Crie banco com nome da URL |
| password authentication failed | Confira DB_USER e DB_PASSWORD |
| Flyway checksum mismatch | Use banco novo de treino; não altere migrations de banco real |
| relation does not exist | Confira migrations, banco selecionado e Flyway |
| Port 8080 already in use | Pare execução anterior ou defina server.port=8081 e ajuste URLs |
| 401 Unauthorized | Use Basic Auth; credencial da API, não do banco |
| 400 Bad Request | Confira JSON, nomes, datas e @Valid |
| 404 Not Found | Confira URL e ID real retornado |
| 409 / 422 | Confira regras de negócio e estado do registro |
| git remote origin already exists | git remote -v; ajuste URL somente se necessário |
| push rejected | Confira branch, login e commits remotos; não force |

## 10. Ordem de prioridade durante a prova

Se duração for 2h30 como a do simulado:
- 0–15 min: ler prova, definir entidades, campos e endpoints, preparar banco.
- 15–45 min: migrations, entidades, DTOs e repositories.
- 45–85 min: services e controllers, operações básicas.
- 85–110 min: validações, segurança, regras específicas e exceções.
- 110–135 min: compilar, rodar, testar HTTP e SQL.
- 135–150 min: revisar, subir GitHub, verificar link e entregar.

Checklist final:
- [ ] URL do banco correta e API iniciada.
- [ ] Rotas, campos, regras e códigos iguais ao enunciado.
- [ ] POST, GET e demais operações solicitadas funcionando.
- [ ] Erros esperados testados e dados visíveis no pgAdmin.
- [ ] Segurança conforme pedido.
- [ ] Repositório contém todos os arquivos de código, sem senha real.
- [ ] Link entregue.

**Observação:** o projeto é uma API backend; não tem tela gráfica de cadastro. A visualização é via navegador em /status, REST Client/Postman para as rotas protegidas e pgAdmin para o banco.
