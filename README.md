# 💱 Conversor de Moedas | Challenge ONE Back End - Java

<p align="center">
  <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/Challenge-ONE-orange?style=for-the-badge" alt="Challenge ONE">
  <img src="https://img.shields.io/badge/Oracle-F80000?style=for-the-badge&logo=oracle&logoColor=white" alt="Oracle">
  <img src="https://img.shields.io/badge/Alura-0078D4?style=for-the-badge" alt="Alura">
</p>

## 📋 Sobre o Projeto

Este é um **Conversor de Moedas** desenvolvido em Java como parte do **Challenge ONE Back End** da **Alura** em parceria com a **Oracle**. O projeto permite converter valores entre diferentes moedas utilizando taxas de câmbio em tempo real através de uma API externa.

### 🎯 Objetivo

Desenvolver uma aplicação console que permita ao usuário converter valores entre diferentes moedas de forma simples e intuitiva, aplicando conceitos de programação orientada a objetos, consumo de APIs e tratamento de dados JSON.

## ⚡ Funcionalidades

O conversor oferece as seguintes opções de conversão:

- 🇺🇸➡️🇦🇷 **Dólar** para **Peso Argentino**
- 🇦🇷➡️🇺🇸 **Peso Argentino** para **Dólar**
- 🇺🇸➡️🇧🇷 **Dólar** para **Real Brasileiro**
- 🇧🇷➡️🇺🇸 **Real Brasileiro** para **Dólar**
- 🇺🇸➡️🇨🇴 **Dólar** para **Peso Colombiano**
- 🇨🇴➡️🇺🇸 **Peso Colombiano** para **Dólar**

### ✨ Características

- ✅ Interface de console intuitiva
- ✅ Taxas de câmbio em tempo real
- ✅ Tratamento de erros e validação de entrada
- ✅ Menu interativo com opções numeradas
- ✅ Conversão bidirecional entre moedas

## 🛠️ Tecnologias Utilizadas

- **Java 8+** - Linguagem de programação principal
- **Gson** - Biblioteca para manipulação de JSON
- **HTTP Client** - Para requisições à API
- **ExchangeRate-API** - API para obtenção das taxas de câmbio
- **Scanner** - Para entrada de dados do usuário

## 🏗️ Estrutura do Projeto

```
ConversorDeMoedas/
├── src/
│   ├── Main.java              # Classe principal com menu e interface
│   ├── ConverteMoeda.java     # Classe responsável pelas conversões
│   └── ConversaoValor.java    # Classe para comunicação com a API
├── .gitignore
├── Challenge-ConversorDeMoedas.iml
└── README.md
```

### 📁 Descrição das Classes

- **`Main.java`**: Contém o método main e a interface do usuário com menu interativo
- **`ConverteMoeda.java`**: Gerencia as diferentes opções de conversão entre moedas
- **`ConversaoValor.java`**: Responsável pela comunicação com a API e processamento dos dados JSON

## 🚀 Como Executar

### Pré-requisitos

- Java 8 ou superior instalado
- Conexão com a internet (para acessar a API)
- IDE Java (IntelliJ IDEA, Eclipse, VS Code) ou terminal

### Passos para Execução

1. **Clone o repositório:**
   ```bash
   git clone https://github.com/alexbrasil25/ConversorDeMoedas.git
   cd ConversorDeMoedas
   ```

2. **Compile o projeto:**
   ```bash
   javac -cp ".:lib/*" src/*.java
   ```

3. **Execute a aplicação:**
   ```bash
   java -cp ".:lib/*:src" Main
   ```

### 🎮 Como Usar

1. Execute o programa
2. Escolha uma opção do menu (1-7)
3. Digite o valor que deseja converter
4. Visualize o resultado da conversão
5. Repita o processo ou escolha a opção 7 para sair

## 🌐 API Utilizada

O projeto utiliza a **ExchangeRate-API** para obter taxas de câmbio atualizadas:

- **URL Base**: `https://v6.exchangerate-api.com/v6/`
- **Endpoint**: `/pair/{moeda_origem}/{moeda_destino}/{valor}`
- **Formato de Resposta**: JSON

### Exemplo de Requisição:
```
https://v6.exchangerate-api.com/v6/b33ecca57930996a7ab0b6f3/pair/USD/BRL/100
```

## 🎨 Exemplo de Uso

```
*******************************************************************************
Seja Bem-vindo(a) ao Conversor de Moedas:

1) Dólar ==> Peso Argentino
2) Peso Argentino ==> Dólar
3) Dólar ==> Real Brasileiro
4) Real Brasileiro ==> Dólar
5) Dólar ==> Peso Colombiano
6) Peso Colombiano ==> Dólar
7) Sair
Escolha uma opção válida:
*******************************************************************************

3
Digite o valor que deseja converter: 
100
Valor 100.0[USD] corresponde ao valor final de =>> 518.50 [BRL]
```

## 🔧 Possíveis Melhorias

- 🔄 Adicionar mais moedas para conversão
- 💾 Implementar cache para reduzir chamadas à API
- 🎨 Criar interface gráfica (GUI) com Swing
- 📊 Adicionar histórico de conversões
- 🌡️ Incluir conversor de temperatura como extra
- ⚙️ Configuração de API key via arquivo de propriedades

## 👨‍💻 Autor

**Alex Brasil**
- GitHub: [@alexbrasil25](https://github.com/alexbrasil25)

## 🙏 Agradecimentos

- **[Alura](https://www.alura.com.br/)** - Plataforma de ensino
- **[Oracle](https://www.oracle.com/)** - Programa ONE (Oracle Next Education)
- **[ExchangeRate-API](https://exchangerate-api.com/)** - API de taxas de câmbio
- Instrutores e comunidade do Challenge ONE

## 📄 Licença

Este projeto foi desenvolvido para fins educacionais como parte do Challenge ONE Back End Java.

---

<p align="center">
  <strong>Desenvolvido com ❤️ durante o Challenge ONE Back End - Java</strong>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/challengeoneconversorlatam5-orange?style=for-the-badge" alt="Challenge Badge">
</p>