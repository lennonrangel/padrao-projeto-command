# Padrão de Projeto Command

Projeto desenvolvido para a disciplina de **Arquitetura e Projeto de Software**.

Este projeto demonstra a implementação do padrão comportamental **Command**, que tem como objetivo encapsular uma solicitação como um objeto, permitindo parametrizar ações, desacoplar quem faz a requisição de quem executa a operação e facilitar a extensão do sistema.

O padrão foi aplicado para modelar um **sistema de empréstimo de livros em uma biblioteca**. Cada operação é representada por um comando específico que implementa a interface `Comando`, permitindo que diferentes ações sejam executadas de forma padronizada.

## Diagrama de Classes:

<img width="3476" height="2399" alt="Image" src="https://github.com/user-attachments/assets/6eee3053-001c-41aa-94a6-148494b1f6b5" />

## Estrutura

| Classe | Papel |
|---------|---------|
| `Comando` | Interface que define a operação de execução dos comandos |
| `EmprestarLivroComando` | Comando concreto responsável por realizar o empréstimo de um livro |
| `DevolverLivroComando` | Comando concreto responsável pela devolução de um livro |
| `Livro` | Objeto que recebe as operações executadas pelos comandos |
| `Bibliotecario` | Invocador responsável por acionar os comandos |

## Funcionamento

O padrão Command separa a solicitação de uma ação da sua execução.

A interface `Comando` define o método de execução, enquanto cada comando concreto implementa uma operação específica sobre o objeto `Livro`.

O `Bibliotecario` atua como invocador, recebendo um comando e executando-o sem precisar conhecer os detalhes da operação realizada.

Exemplo de uso:

```java
Livro livro = new Livro("Dom Casmurro");

Comando emprestar = new EmprestarLivroComando(livro);
Bibliotecario bibliotecario = new Bibliotecario();

bibliotecario.executarComando(emprestar);
```

Para devolver o livro:

```java
Comando devolver = new DevolverLivroComando(livro);
bibliotecario.executarComando(devolver);
```

Dessa forma, novas operações podem ser adicionadas sem alterar a lógica do invocador.

## Vantagens

- Desacopla quem solicita a ação de quem a executa
- Facilita a inclusão de novos comandos sem modificar código existente
- Organiza responsabilidades em classes específicas
- Melhora a manutenção e a legibilidade do sistema
- Segue o princípio Aberto/Fechado (Open/Closed Principle)

## Como executar

Abrir o projeto no IntelliJ como um projeto Maven e executar os testes localizados em:

- `BibliotecarioTest`