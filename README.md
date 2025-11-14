# Aplicativo de Saúde - Calculadoras IMC e RMC

## 📱 Sobre o Projeto

Aplicativo Android desenvolvido em Kotlin com Jetpack Compose que oferece ferramentas para cálculo de índices de saúde.

## 👨‍💻 Equipe

- **Pedro Chiosini Scalabrin** - RM 98914

## 🎯 Funcionalidades

### 1. **Tela de Login**
- Autenticação simples com nome e senha
- Senha fixa: `123456`
- Validação de campos obrigatórios

### 2. **Menu Principal**
Três opções principais:
- Cálculo de IMC
- Cálculo de RMC (Taxa Metabólica Basal)
- Informações da Equipe

### 3. **Calculadora de IMC**
- Cálculo do Índice de Massa Corporal
- Entrada de altura (em metros) e peso (em kg)
- Classificação automática do resultado:
  - Abaixo do peso (< 18,5)
  - Peso normal (18,5 - 24,9)
  - Sobrepeso (25,0 - 29,9)
  - Obesidade Grau I (30,0 - 34,9)
  - Obesidade Grau II (35,0 - 39,9)
  - Obesidade Grau III (≥ 40,0)
- Tabela de referência de classificação

### 4. **Calculadora de RMC/TMB**
- Cálculo da Taxa Metabólica Basal usando a Fórmula de Harris-Benedict
- Entrada de:
  - Peso (em kg)
  - Altura (em cm)
  - Idade (em anos)
  - Sexo (Masculino/Feminino)
- Resultado em kcal/dia
- Cálculo de gasto calórico por nível de atividade:
  - Sedentário
  - Levemente ativo
  - Moderadamente ativo
  - Muito ativo
  - Extremamente ativo

### 5. **Tela de Equipe**
- Exibição dos integrantes do projeto
- Informações: Nome e RM

## 🛠️ Tecnologias Utilizadas

- **Kotlin** - Linguagem de programação
- **Jetpack Compose** - Framework moderno para UI Android
- **Material Design 3** - Design system
- **Android SDK** - Plataforma de desenvolvimento

## 📐 Arquitetura

- **UI Layer**: Telas composable separadas por funcionalidade
- **Navigation**: Sistema de navegação simples baseado em estados
- **State Management**: Estados locais com `remember` e `mutableStateOf`

## 📱 Estrutura de Navegação

```
Login (senha: 123456)
    ↓
Menu Principal
    ├── Calculadora de IMC → Resultado → Voltar ao Menu
    ├── Calculadora de RMC → Resultado → Voltar ao Menu
    └── Equipe → Voltar ao Menu
```

## 🚀 Como Executar

1. Abra o projeto no Android Studio
2. Sincronize o Gradle
3. Execute em um emulador ou dispositivo físico
4. Use a senha `123456` para fazer login

## 📝 Credenciais de Teste

- **Senha**: `123456`
- Qualquer nome pode ser usado

## 🎨 Interface

- Design moderno com Material Design 3
- Tema dinâmico
- Interface responsiva e intuitiva
- Validação de campos com mensagens de erro claras
- Cards para exibição de resultados

## 📊 Fórmulas Utilizadas

### IMC
```
IMC = peso(kg) / altura(m)²
```

### Taxa Metabólica Basal (Harris-Benedict)

**Homens:**
```
TMB = 88.362 + (13.397 × peso) + (4.799 × altura) - (5.677 × idade)
```

**Mulheres:**
```
TMB = 447.593 + (9.247 × peso) + (3.098 × altura) - (4.330 × idade)
```

## 📄 Licença

Projeto desenvolvido para fins acadêmicos - FIAP

---

**Desenvolvido com ❤️ por Pedro Chiosini Scalabrin**
