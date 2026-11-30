# Baozi Store – API REST

Trabalho de Desenvolvimento Web Back-End (UNINTER) – Filipe Mota Siqueira, RU 5203865.

API REST simples para a Baozi Store (loja de pão chinês) com CRUD de **clientes**, **produtos** e **pedidos**.

**Tecnologias:** Java 17, Spring Boot 3.3, Spring Data JPA, H2 (banco relacional em arquivo), Postman.

## Estrutura (padrão MVC do Spring)

```
src/main/java/br/com/baozistore
├── BaoziStoreApplication.java   -> classe principal
├── model/        Cliente, Produto, Pedido (entidades JPA)
├── repository/   ClienteRepository, ProdutoRepository, PedidoRepository (Spring Data JPA)
├── controller/   ClienteController, ProdutoController, PedidoController (endpoints REST/JSON)
└── dto/          PedidoRequest (JSON de entrada do pedido)
```

## Endpoints

| Método | Endpoint | Ação |
|---|---|---|
| POST | /clientes | Cadastrar cliente |
| GET | /clientes | Listar clientes |
| GET | /clientes/{id} | Consultar cliente por ID |
| PUT | /clientes/{id} | Atualizar cliente (opcional) |
| DELETE | /clientes/{id} | Apagar cliente |
| POST | /produtos | Cadastrar produto |
| GET | /produtos | Listar produtos |
| GET | /produtos/{id} | Consultar produto por ID |
| PUT | /produtos/{id} | Atualizar produto (opcional) |
| DELETE | /produtos/{id} | Apagar produto |
| POST | /pedidos | Registrar pedido |
| GET | /pedidos | Listar pedidos |
| GET | /pedidos/{id} | Consultar pedido por ID |
| PUT | /pedidos/{id} | Atualizar pedido (opcional) |
| DELETE | /pedidos/{id} | Apagar pedido |

Exemplos de JSON:

```json
POST /clientes  { "nome": "Filipe5203865", "clienteDesde": "2026-11-30" }
POST /produtos  { "nome": "Baozi de Porco", "preco": 6.50, "estoque": true }
POST /pedidos   { "clienteId": 1, "produtoId": 1, "quantidade": 6 }
```

## Como rodar

**IntelliJ IDEA (mais fácil):** File → Open → escolha a pasta `baozi-store` → espere o Maven baixar as dependências → abra `BaoziStoreApplication.java` → botão ▶ Run. Se pedir JDK, use *Download JDK* e escolha a versão 17 ou superior.

**Terminal (com Maven instalado):**

```bash
mvn spring-boot:run
```

A API sobe em `http://localhost:8080`. O console do banco fica em `http://localhost:8080/h2-console` (JDBC URL `jdbc:h2:file:./data/baozistore`, usuário `sa`, senha vazia).

Para zerar o banco (e os IDs voltarem a começar do 1), pare a aplicação e apague a pasta `data/`.

## Testes no Postman

Importe `postman/BaoziStore.postman_collection.json` (Import → arquivo) e rode as requisições na ordem das pastas: POST → GET geral → GET por ID → DELETE.
