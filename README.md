# 🪙 Conversor de Moedas

Bem-vindo(a) a este repositório! Ele foi desenvolvido como parte dos desafios práticos do programa **Oracle Next Education (ONE)**, em parceria com a **Alura**. Atualmente, estou cursando a trilha de **Back-end em Java**, e esta aplicação é fruto dos conhecimentos adquiridos ao longo dos estudos.

## 📝 Sobre o Repositório

Este repositório contém uma aplicação interativa via console (terminal) que realiza a conversão de valores entre diferentes moedas em tempo real. O sistema faz requisições HTTP para consumir os dados da [ExchangeRate-API](https://www.exchangerate-api.com/) e obter as taxas de câmbio mais atualizadas. 

Como estudante de Sistemas de Informação, sou apaixonada por criar soluções funcionais e intuitivas, e este projeto reflete mais um passo na minha expansão de conhecimentos para o desenvolvimento Back-end.

**Opções de conversão disponíveis:**
* Dólar (USD) ⇄ Real Brasileiro (BRL)
* Libra Esterlina (GBP) ⇄ Real Brasileiro (BRL)
* Dólar (USD) ⇄ Peso Argentino (ARS)

## 🛠️ Tecnologias Utilizadas

* **Java**: Lógica principal e menu interativo.
* **HttpClient (Java 11+)**: Para realizar as requisições web (`HttpRequest` e `HttpResponse`).
* **Gson**: Biblioteca do Google utilizada para fazer o *parsing* (leitura e conversão) do formato JSON retornado pela API.
* **Variáveis de Ambiente**: Implementação de boas práticas de segurança ocultando a chave da API (`API_KEY_CONVERSOR`).

## 🚀 Como Executar

1. Clone este repositório para a sua máquina local.
2. Certifique-se de ter o **Java** instalado e adicione a biblioteca **Gson** às dependências do seu projeto (via Maven ou arquivo `.jar`).
3. Crie uma conta gratuita na ExchangeRate-API para obter a sua chave de acesso.
4. Configure uma variável de ambiente no seu sistema operacional ou na sua IDE chamada `API_KEY_CONVERSOR` com o valor da sua chave.
5. Compile e execute a classe `Principal` para abrir o menu interativo!
