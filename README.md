# Controle de Pedidos e Clientes
### Desenvolvido por: Laura Miranda e Túlio Canavesi Morato

Aplicativo Android desenvolvido em **Kotlin** com **Jetpack Compose** para gerenciamento completo de clientes, produtos e pedidos. Projeto final da disciplina de Introdução a Dispositivos Móveis do IFSP.

---

## Funcionalidades

| Módulo | Descrição |
|--------|-----------|
| **Login** | Autenticação com usuário e senha armazenados no banco Room |
| **Clientes** | Cadastro, edição, exclusão e listagem com LazyColumn |
| **Produtos** | Cadastro com nome, descrição, valor e quantidade em estoque |
| **Pedidos** | Relacionamento Cliente-Produto com DatePicker e TimePicker |
| **Configurações** | Tema escuro/claro e nome do usuário via DataStore |

---

## Tecnologias Utilizadas

| Tecnologia | Versão | Uso |
|------------|--------|-----|
| Kotlin | 1.9.x | Linguagem principal |
| Jetpack Compose | BOM 2024.02 | Interface declarativa |
| Material 3 | Latest | Design system moderno |
| Navigation Compose | 2.7.7 | Navegação entre telas |
| Room Database | 2.7.2 | Persistência local (SQLite) |
| DataStore | 1.0.0 | Preferências do usuário |
| StateFlow/Flow | Kotlin Coroutines | Programação reativa |
| MVVM | — | Arquitetura em camadas |

---

## Arquitetura do Projeto
com.example.controlepedidos/
├── ui/
│   ├── theme/           → Cores, tipografia e tema do app
│   ├── screens/         → Telas (Login, Home, Clientes, Produtos, Pedidos, Configurações)
│   └── viewmodel/       → Lógica de negócio (MVVM)
├── data/
│   ├── database/        → AppDatabase (Room)
│   ├── dao/             → Data Access Objects (CRUD)
│   ├── entity/          → Tabelas do banco (Usuario, Cliente, Produto, Pedido)
│   └── repository/      → Abstração de acesso a dados
├── domain/
│   └── model/           → Modelos de relacionamento (PedidoCompleto)
├── navigation/
│   ├── Screen.kt        → Rotas do app (Sealed Class)
│   └── NavGraph.kt      → Configuração do NavHost
├── datastore/
│   └── PreferenciasDataStore.kt  → Persistência de configurações
├── MainActivity.kt
└── ControlePedidosApplication.kt

## Como Executar

### Pré-requisitos
- Android Studio Hedgehog (2023.1.1) ou superior
- JDK 17
- Android SDK API 24+

### Passos
1. Clone o repositório:
   ```bash
   git clone https://github.com/tcmorato/ControlePedidos.git
