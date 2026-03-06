# Sistema FiapRide

Este é um projeto simples em **Java** que simula um sistema básico de passageiros para um aplicativo de transporte chamado **FiapRide**. O sistema permite cadastrar passageiros, adicionar saldo e pagar viagens utilizando esse saldo.

## Estrutura do Projeto

O projeto possui dois arquivos principais:

- **SistemaPrincipal.java**  
  Classe principal do sistema. Responsável por iniciar o programa, criar objetos `Passageiro`, adicionar saldo e simular o pagamento de viagens.

- **Passageiro.java**  
  Classe que representa um passageiro do sistema. Contém os atributos privados e métodos responsáveis por gerenciar saldo e informações do usuário.

## Atributos do Passageiro

Cada passageiro possui os seguintes atributos:

- `nome`
- `cpf`
- `saldo`

Os atributos são **privados** e são acessados através de **métodos getters**, garantindo **encapsulamento e maior segurança dos dados**.

## Funcionalidades

O sistema permite:

- Criar passageiros com nome e CPF
- Adicionar saldo na conta do passageiro
- Pagar viagens utilizando o saldo disponível
- Verificar saldo atual do passageiro
- Exibir informações básicas do usuário

## Regras do Sistema

Algumas validações foram implementadas:

- Não é possível adicionar saldo menor ou igual a zero
- Não é possível pagar uma viagem sem saldo suficiente
- Não é permitido definir saldo negativo
- Os atributos sensíveis possuem **setters privados** para proteger os dados

## Tecnologias Utilizadas

- **Java**
- **Programação Orientada a Objetos (POO)**

## Objetivo

Este projeto foi desenvolvido com fins educacionais para praticar conceitos importantes de Java, como:

- criação de classes e objetos
- construtores
- encapsulamento
- métodos com validação
- manipulação de atributos privados
