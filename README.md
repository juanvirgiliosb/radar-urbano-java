# 🚦 Simulador de Radar Urbano

Projeto prático desenvolvido em Java para consolidar fundamentos de lógica de programação, estruturas condicionais, laços de repetição e manipulação de entrada de dados no console.

## 📋 Funcionalidades
- Lê a velocidade de um veículo informada pelo usuário via terminal.
- Verifica se o veículo ultrapassou o limite da via (**60 km/h**).
- Informa imediatamente se há aplicação de **MULTA** ou **SEM MULTA**.
- Permite realizar múltiplas consultas em sequência através de um menu interativo (`S/N`), encerrando o sistema de forma controlada quando desejado.

## 🛠️ Tecnologias e Conceitos Utilizados
- **Linguagem:** Java
- **Entrada de dados:** Classe `Scanner`
- **Estruturas de decisão:** `if / else`
- **Estrutura de repetição:** Laço `do...while`
- **Manipulação de Strings/Caracteres:** Métodos `.toUpperCase()` e `.charAt(0)` para padronizar a resposta do usuário
- **Ambiente de desenvolvimento:** Online Java Compiler

## 🚀 Como executar
1. Certifique-se de ter o **Java (JDK)** instalado na sua máquina ou utilize um compilador online (como o OnlineGDB / Online Java Compiler).
2. Baixe ou copie o código do arquivo `Main.java`.
3. Compile e execute o programa:
   ```bash
   javac Main.java
   java Main
   ```
4. Digite a velocidade desejada no console e escolha `S` para testar outro veículo ou `N` para encerrar.
