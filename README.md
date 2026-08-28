# Contrato de Jogos — ACMEWebbasierte Videospiele

O sistema simula a automação dos negócios de uma empresa de jogos eletrônicos online. Este projeto foi desenvolvido para a disciplina de Programação Orientada a Objetos (PUCRS - 2026/1), sob orientação do Prof. Marcelo H. Yamaguti. 

O diferencial técnico deste projeto é a utilização do ecossistema **Spring Boot** aliado ao **Vaadin** para a construção de uma interface web moderna e interativa, indo além do uso tradicional de interfaces gráficas desktop em Java.

## Minhas Contribuições
Fui responsável por desenvolver módulos fundamentais do sistema, atuando desde a modelagem de domínio até a interface com o usuário e persistência de dados. Minhas principais entregas (mapeadas via branches) incluíram:

* **Modelagem de Domínio e Orientação a Objetos:** Criação das classes de base do sistema, incluindo a classe `Individual` (aplicando herança), estruturação das formas de pagamento (`CartaoCredito` e `Pix`) e definição das categorias de jogos via Enumeração (`enumCategoria`).
* **Lógica de Negócios e Encapsulamento:** Estruturação da classe principal da aplicação (`MainApp`), aplicação de encapsulamento e desenvolvimento do método central `calculaValorFinal` na classe `Contrato`, responsável por aplicar as regras dinâmicas de descontos e acréscimos.
* **Desenvolvimento Web:** Desenvolvimento das telas interativas de cadastro (Tela de Cadastrar Jogo) e de exibição de dados (Tela de Relatório de Jogos) utilizando **Spring Boot** e **Vaadin**.
* **Persistência de Dados:** Implementação da funcionalidade de exportação e salvamento de todos os dados do sistema em formato CSV, garantindo a integridade e retenção das informações gerenciadas pela aplicação.

## Funcionalidades Gerais do Sistema
* Cadastro de clientes corporativos (CNPJ) e individuais (CPF).
* Cadastro de jogos exclusivos divididos nas categorias Aventura, Estratégia e Corrida.
* Gerenciamento de contratos de uso por período (em dias), armazenando-os inicialmente em uma fila.
* Cálculo dinâmico do valor final do contrato com base na forma de pagamento (Cartão de Crédito ou PIX) e na categoria do jogo escolhido.
* Consultas avançadas, como identificar o jogo com maior valor diário, o contrato mais caro e o cliente com maior montante contratado.
* Salvamento e carregamento (persistência) de todos os dados do sistema em arquivos CSV.

## Tecnologias e Arquitetura
* **Linguagem:** Java 
* **Framework Backend:** Spring Boot
* **Framework Web / UI:** Vaadin
* **Estrutura de Dados:** Utilização de Coleções da API Java para armazenamento de objetos.
* **Fundamentos POO:** Herança, classes abstratas, interfaces, enumerações, composição e encapsulamento.
* **Manipulação de Arquivos:** Leitura e escrita de dados em arquivos de texto (CSV) para persistência.

---
*Desenvolvido em parceria com (https://github.com/aaamenezes) e (https://github.com/dougvivian)*
