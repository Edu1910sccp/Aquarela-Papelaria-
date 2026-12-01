# 🎨 Aquarela Papelaria

<p align="center">
  <img src="https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white" alt="Android" />
  <img src="https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" alt="Kotlin" />
  <img src="https://img.shields.io/badge/Jetpack_Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white" alt="Compose" />
  <img src="https://img.shields.io/badge/SQLite-003B57?style=for-the-badge&logo=sqlite&logoColor=white" alt="Room" />
</p>

---

## 📖 Visão Geral
A **Aquarela** ajuda as pessoas a transformarem ideias ou conceitos em produtos físicos impressos (canecas, botons, apostilas), eliminando a necessidade de deslocamento presencial para cada etapa do pedido.

> **Pitch:** Facilidade e controle na palma da mão para quem busca personalização e agilidade gráfica.

---

## 📂 Estrutura do Projeto

```text
├── app/                  # Projeto Android (Raiz)
│   ├── app/              # Módulo Principal do Aplicativo
│   │   └── src/          # Código-fonte (Kotlin/Java) e Recursos
│   ├── build.gradle.kts  # Configurações de build do projeto
│   └── settings.gradle.kts
├── docs/                 # Documentação e especificações
│   └── telas/            # Capturas de tela da interface
└── README.md             # Documentação principal (este arquivo)
```

---

## 🔍 O Problema e a Solução

**O Problema:** Atualmente, quem deseja um produto personalizado precisa ir até a loja física para explicar o pedido e não possui um canal simples para acompanhar o status da produção ou seu histórico.

**A Solução:** Um aplicativo centralizado onde o usuário registra o pedido de casa, escolhe o produto e acompanha se ele está "Em aberto", "Pronto" ou "Entregue".

---

## 🖼️ Protótipo e Interface

| Pedidos | Novo Pedido | Estoque | Novo Material |
| :---: | :---: | :---: | :---: |
| ![Tela de pedidos](docs/telas/01-pedidos.png) | ![Tela de novo pedido](docs/telas/02-novo-pedido.png) | ![Tela de estoque](docs/telas/03-estoque.png) | ![Tela de novo material](docs/telas/04-novo-material.png) |

🔗 **[Visualizar Protótipo Interativo no Figma](https://www.figma.com/design/aGKY9fQi4fqQMsaLlFerOS/Aquarela?node-id=0-1&t=5QbIWXBvJo3ShDJx-1)**

---

## 🚀 Funcionalidades (MVP)

- [x] **F1 [Essencial]** - Cadastrar/listar produtos (caneca, botom, impressão)
- [x] **F2 [Essencial]** - Criar pedido vinculado a um cliente e um produto
- [x] **F3 [Essencial]** - Listar pedidos com status (Em aberto / Pronto / Entregue)
- [ ] **F4 [Desejável]** - Buscar/filtrar pedidos por cliente ou status

---

## 🛠️ Stack Técnico

*   **UI:** Jetpack Compose + Material 3
*   **Dados:** [Room Database](https://developer.android.com/training/data-storage/room) + SQLite
*   **Assincronismo:** Kotlin Coroutines + Flow
*   **Navegação:** Navigation Compose

---

## 👥 Equipe e Responsabilidades

| Integrante | Papel Principal |
| :--- | :--- |
| **David** | Dev / Telas e UI |
| **Eduardo** | Dev / Camada de Dados (Room) |
| **Iraquitan** | Design e Identidade Visual |
| **Arthur** | Documentação, Build e Entrega |

---

## 🤖 Acordo de Trabalho com IA

1.  **Revisão Obrigatória:** Ninguém aceita mudanças do Agent Mode sem ler a mudança inteira.
2.  **Documentação:** Quem aceitou o código escreve o comentário de fronteira do arquivo.
3.  **Sincronização:** Antes de cada marco, o grupo revisa junto o que foi feito.
4.  **Segurança:** Nenhuma chave de API ou senha vai para o prompt.

---

## 📅 Cronograma de Marcos (Milestones)

| Marco | Descrição | Prazo | Status |
| :---: | :--- | :---: | :---: |
| M1 | Canvas + Repositório | 16/09 | ✅ |
| M2 | PRD + Protótipo | 30/09 | ✅ |
| M3 | Funcionalidade Base (Lista + Ação) | 21/10 | ⏳ |
| M4 | Persistência Room Completa | 11/11 | 📅 |
| M5 | Identidade Visual + APK Release | 25/11 | 📅 |
| M6 | Entrega Final e Materiais de Loja | 02/12 | 📅 |

---

## ✅ Definição de Pronto (DoD)

- [ ] Estabilidade: 5 min de uso sem crashes.
- [ ] Dados Reais: Sem textos "mockados" na interface final.
- [ ] UX: Mensagens de erro claras para o usuário.
- [ ] Branding: Ícone e cores próprias configuradas.
- [ ] Documentação: `AGENTS.md` e `USO_DE_IA.md` preenchidos.

---

## 📋 Informações Acadêmicas
*   **Integrantes:** Eduardo, Arthur, Iraquitan e David
*   **Turma:** 3º ano A - Ensino Médio
*   **Repositório Oficial:** [GitHub - Aquarela Papelaria](https://github.com/Edu1910sccp/Aquarela-Papelaria-)

---
<p align="center"><i>Projeto desenvolvido para a disciplina de Desenvolvimento Móvel.</i></p>
