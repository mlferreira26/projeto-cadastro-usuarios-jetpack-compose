# Aplicativo de Cadastro de Usuários com Jetpack Compose

Este projeto apresenta o desenvolvimento de um aplicativo Android moderno utilizando **Kotlin** e **Jetpack Compose**, aplicando conceitos essenciais como **ViewModel**, **StateFlow**, navegação entre telas e componentes reutilizáveis.

## 🚀 Funcionalidades

- **Tela de Listagem**: Exibe automaticamente a lista de usuários cadastrados.
- **Tela de Cadastro**: Formulário para inserção de novos usuários (Nome, E-mail e Idade).
- **Atualização Reativa**: A interface é atualizada automaticamente ao adicionar um novo usuário utilizando `StateFlow`.
- **Navegação**: Gerenciamento de rotas entre a tela principal e a tela de cadastro.

## 🛠️ Tecnologias Utilizadas

- **Kotlin**: Linguagem de programação oficial para Android.
- **Jetpack Compose**: Toolkit moderno para construção de interfaces nativas.
- **Material 3**: Design system para uma interface moderna e limpa.
- **ViewModel & StateFlow**: Gerenciamento de estado e lógica de negócio.
- **Navigation Compose**: Navegação declarativa entre telas.

## 📂 Estrutura do Projeto

O projeto segue uma arquitetura organizada em camadas:

- `model`: Definição dos dados (`Usuario`).
- `viewmodel`: Lógica de gerenciamento de dados e estado.
- `ui/components`: Componentes visuais reutilizáveis.
- `ui/screens`: Telas do aplicativo.
- `navigation`: Configuração de rotas e navegação.

## 📝 Como executar

Como este é um projeto Android, você precisará do **Android Studio** instalado:

1. Clone este repositório.
2. Abra o projeto no Android Studio.
3. Sincronize os arquivos do Gradle.
4. Execute em um emulador ou dispositivo físico.

---
*Projeto desenvolvido como parte de uma atividade prática de desenvolvimento Android moderno.*
