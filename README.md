# Conversor de Moedas - Challenge ONE

![Badge](https://img.shields.io/badge/STATUS-CONCLUÍDO-green)

## Descrição do Projeto
Este projeto é um conversor de moedas desenvolvido como parte do Challenge de Java do programa ONE (Oracle Next Education). A aplicação funciona via console, permitindo ao usuário escolher entre diferentes opções de conversão de moedas. As taxas de câmbio são obtidas em tempo real através do consumo de uma API externa, garantindo que os valores sejam sempre atuais.

## Funcionalidades
- **Conversão de Moedas:** Permite a conversão entre 6 pares de moedas diferentes, incluindo Dólar Americano (USD), Real Brasileiro (BRL), Peso Argentino (ARS) e Peso Colombiano (COP).
- **Interação via Console:** A interface com o usuário é feita através de um menu de texto simples e intuitivo no console.
- **Taxas de Câmbio em Tempo Real:** Utiliza a API da [ExchangeRate-API](https://www.exchangerate-api.com/) para buscar as cotações mais recentes.

## Tecnologias Utilizadas
- **Java 21:** Versão da linguagem Java utilizada no desenvolvimento.
- **Maven:** Ferramenta de automação e gerenciamento de dependências.
- **Google GSON:** Biblioteca para converter objetos Java em sua representação JSON e vice-versa.

## Como Executar o Projeto

### Pré-requisitos
- Ter o Java Development Kit (JDK) na versão 21 ou superior instalado.
- Ter o Apache Maven instalado e configurado no seu sistema.

### Passo a Passo
1. **Clone o repositório:**
   ```bash
   git clone https://github.com/seu-usuario/conversor-de-moedas.git
   ```
2. **Navegue até o diretório do projeto:**
   ```bash
   cd conversor-de-moedas
   ```
3. **Compile e execute a aplicação com Maven:**
   O Maven cuidará de baixar as dependências e executar o projeto. Use o seguinte comando:
   ```bash
   mvn compile exec:java -Dexec.mainClass="com.conversor.Principal"
   ```

## Autora
Desenvolvido por **Karina Araújo**.
