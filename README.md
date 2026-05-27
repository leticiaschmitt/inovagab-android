# 🚀 INOVAGAB

Aplicativo mobile desenvolvido em Kotlin com Android Studio e Firebase, criado como projeto acadêmico para a FIAP.

O INOVAGAB é uma plataforma de inovação corporativa que permite o cadastro, gerenciamento e acompanhamento de ideias e projetos dentro de uma empresa, promovendo colaboração, inovação e engajamento entre operadores, gestores e lideranças.

---

# 📱 Funcionalidades

- Login de usuários
- Cadastro de ideias
- Cadastro de projetos
- Dashboard para liderança
- Ranking de engajamento
- Diretrizes estratégicas
- Navegação entre perfis
- Integração com Firebase
- Estrutura MVVM

---

# 🛠️ Tecnologias utilizadas

- Kotlin
- Android Studio
- Jetpack Compose
- Firebase Authentication
- Firebase Firestore
- MVVM Architecture
- Navigation Compose

---

# 🧠 Arquitetura do projeto

O projeto foi desenvolvido utilizando a arquitetura MVVM, separando responsabilidades em:

- Model
- Repository
- ViewModel
- UI/Screens
- Navigation

Essa estrutura facilita:
- manutenção
- escalabilidade
- reutilização de código
- organização da aplicação

---

# 📂 Estrutura do projeto

```bash
app/src/main/java/com/fiap/inovagab
│
├── data
├── firebase
├── model
│   ├── Idea
│   ├── Project
│   ├── StrategicGuideline
│   └── User
│
├── repository
│   ├── AuthRepository
│   ├── IdeaRepository
│   ├── ProjectRepository
│   ├── StrategicGuidelineRepository
│   └── UserRepository
│
├── ui
│   ├── components
│   ├── navigation
│   │   └── AppNavigation.kt
│   │
│   ├── screens
│   │   ├── LoginScreen.kt
│   │   ├── HomeScreen.kt
│   │   ├── RankingScreen.kt
│   │   ├── ProjectsScreen.kt
│   │   ├── CreateIdeaScreen.kt
│   │   ├── CreateProjectScreen.kt
│   │   ├── LeaderDashboardScreen.kt
│   │   ├── LeaderHomeScreen.kt
│   │   ├── ManagerHomeScreen.kt
│   │   ├── ManagerIdeasScreen.kt
│   │   ├── OperatorHomeScreen.kt
│   │   ├── MyIdeasScreen.kt
│   │   └── StrategicGuidelinesScreen.kt
│   │
│   └── theme
│       ├── Color.kt
│       ├── Theme.kt
│       └── Type.kt
│
├── utils
│
├── viewmodel
│   ├── AuthViewModel
│   ├── DashboardViewModel
│   ├── IdeaViewModel
│   ├── ProjectViewModel
│   ├── RankingViewModel
│   └── StrategicGuidelineViewModel
│
└── MainActivity.kt
```

---

# 🔥 Integração com Firebase

O aplicativo utiliza Firebase para:

- autenticação de usuários
- armazenamento de dados
- gerenciamento de informações da aplicação

⚠️ O arquivo `google-services.json` não foi incluído no repositório por questões de segurança.

---

# ▶️ Como executar o projeto

## Clone o repositório

```bash
git clone https://github.com/leticiaschmitt/inovagab-android.git
```

## Abra no Android Studio

- Open Project
- Aguarde sincronização do Gradle

## Configure o Firebase

Adicione seu arquivo:

```bash
google-services.json
```

na pasta:

```bash
app/
```

## Execute o projeto

- Utilize dispositivo físico
ou
- Emulator Android

---

# 👩‍💻 Desenvolvedora

Letícia Schmitt Rocha  
Estudante de Análise e Desenvolvimento de Sistemas - FIAP

---

# 📚 Projeto acadêmico

Projeto desenvolvido para fins acadêmicos na FIAP, com foco em desenvolvimento mobile, arquitetura de software e integração com serviços em nuvem.
