# Sistema de Gerenciamento de Notebooks

Este é um projeto simples em **Java** que simula o gerenciamento básico de informações de notebooks. O sistema permite criar objetos que representam notebooks e manipular seus dados, como processador, armazenamento e sistema operacional.

## Estrutura do Projeto

O projeto possui dois arquivos principais:

- **MainSystem.java**  
  Classe principal do programa. Responsável por executar o sistema, criar objetos `Notebook` e apresentar um menu para o usuário interagir com as funcionalidades.

- **Notebook.java**  
  Classe que representa um notebook. Contém os atributos privados e métodos para atualizar e exibir suas informações.

## Atributos do Notebook

Cada notebook possui os seguintes atributos:

- `processador`
- `armazenamento`
- `os` (sistema operacional)

Todos os atributos são **privados** e são acessados através de **métodos getters e setters**, seguindo o princípio de **encapsulamento da Programação Orientada a Objetos (POO)**.

## Funcionalidades

O sistema permite:

- Atualizar o processador
- Atualizar o armazenamento
- Instalar sistema operacional
- Exibir informações do notebook
- Visualizar uma saída padrão com dois notebooks

## Tecnologias Utilizadas

- **Java**
- **Programação Orientada a Objetos (POO)**

## Objetivo

Este projeto foi desenvolvido com fins educacionais para praticar conceitos básicos de Java, como:

- criação de classes
- encapsulamento
- métodos
- uso de `switch-case`
- interação com o usuário via terminal
