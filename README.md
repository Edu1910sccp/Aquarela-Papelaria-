# 🎨 Aquarela Papelaria
### *Transformando ideias em impressões, um clique por vez.*

<p align="center">
  <img src="https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white" alt="Android" />
  <img src="https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" alt="Kotlin" />
  <img src="https://img.shields.io/badge/Jetpack_Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white" alt="Compose" />
  <img src="https://img.shields.io/badge/SQLite-003B57?style=for-the-badge&logo=sqlite&logoColor=white" alt="Room" />
</p>

---

## 📖 Visão Geral
A **Aquarela** é uma solução mobile desenvolvida para facilitar o fluxo de pedidos em papelarias e gráficas rápidas. O objetivo é permitir que o registro de produtos personalizados (canecas, botons, apostilas) seja feito de forma ágil, com acompanhamento de status em tempo real.

> **"Facilidade e controle na palma da mão para quem busca personalização e agilidade gráfica."**

---

## 📂 Estrutura do Projeto

```text
├── app/app/src/main/java/br/edu/ifpe/aquarelapapelaria/
│   ├── data/local/      # Configuração Room (Database & DAOs)
│   ├── model/           # Entidades de Dados (Pedido, Cliente)
│   ├── viewmodel/       # Lógica de Interface (MVVM)
│   └── ui/              # Componentes Jetpack Compose & Navegação
├── docs/                # Documentação Técnica e Relatórios
│   └── telas/           # Capturas de tela da Interface
└── README.md            # Guia do Projeto
```

---

## 🖼️ Galeria de Interface

Explore o design intuitivo planejado para a aplicação:

| 📋 Lista de Pedidos | ➕ Novo Pedido | 📦 Estoque | 🛠️ Materiais |
| :---: | :---: | :---: | :---: |
| <img src="docs/telas/01-pedidos.png" width="200" /> | <img src="docs/telas/02-novo-pedido.png" width="200" /> | <img src="docs/telas/03-estoque.png" width="200" /> | <img src="docs/telas/04-novo-material.png" width="200" /> |

🔗 **[Acessar Protótipo Interativo no Figma](https://www.figma.com/design/aGKY9fQi4fqQMsaLlFerOS/Aquarela?node-id=0-1&t=5QbIWXBvJo3ShDJx-1)**

---

## 🚀 Funcionalidades (MVP)

- [x] 📦 **F1 [Essencial]** - Cadastrar/listar produtos e clientes.
- [x] 📝 **F2 [Essencial]** - Criar pedido vinculado a cliente e produto.
- [x] 💾 **F3 [Essencial]** - Persistência local de dados com **Room**.
- [x] 📋 **F4 [Essencial]** - Acompanhamento de status (Aberto / Pronto / Entregue).
- [ ] 🔍 **F5 [Desejável]** - Sistema de busca e filtros avançados.

---

## 🛠️ Stack Técnico

*   **Arquitetura:** MVVM (Model-View-ViewModel).
*   **UI:** Jetpack Compose + Material Design 3.
*   **Banco de Dados:** [Room Database](https://developer.android.com/training/data-storage/room) (SQLite).
*   **Assincronismo:** Kotlin Coroutines & Flow (Reatividade).
*   **Navegação:** Navigation Compose.

---

## ⚙️ Como Executar o Projeto

1.  Clone o repositório:
    ```bash
    git clone https://github.com/Edu1910sccp/Aquarela-Papelaria-.git
    ```
2.  Abra o projeto no **Android Studio Ladybug** (ou superior).
3.  Aguarde a sincronização do Gradle.
4.  Execute no emulador ou dispositivo físico (Mínimo: Android 8.0 - API 26).

---

## 👥 Equipe e Responsabilidades

| Integrante | Papel Principal |
| :--- | :--- |
| **David** | 👨‍💻 Dev UI / UX |
| **Eduardo** | 💾 Dev Dados (Room) |
| **Iraquitan** | 🎨 Designer Visual |
| **Arthur** | 🏗️ Release & Docs |

---

## 📅 Milestones

- [x] **Marco 1:** Definição e Repositório ✅
- [x] **Marco 2:** Prototipagem Figma ✅
- [x] **Marco 3:** Lógica Base (ViewModel + Listas) ✅
- [x] **Marco 4:** Persistência Local (Room) ✅
- [x] **Marco 5:** Identidade Visual e Polimento ✅
- [ ] **Marco 6:** Entrega Final (Dezembro/2024) 📅

---

## 📋 Informações Acadêmicas
*   **Integrantes:** Eduardo, Arthur, Iraquitan e David
*   **Turma:** 3º ano A - Ensino Médio Técnico (IFPE)
*   **Repositório Oficial:** [GitHub - Aquarela Papelaria](https://github.com/Edu1910sccp/Aquarela-Papelaria-)

---
<p align="center"><i>Projeto acadêmico desenvolvido para a Aquarela Papelaria.</i></p>
