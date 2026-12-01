# Sistema de Biblioteca - Prática 07 (Padrão GoF Mediator)

Este repositório contém a evolução do sistema de gerenciamento de biblioteca desenvolvido em Java, aplicando padrões de projeto orientados a objetos (SOLID e Gang of Four).

## Objetivo da Prática
Implementar o padrão de projeto comportamental **Mediator**, centralizando a comunicação e as regras de negócio entre os objetos do sistema (`Usuario`, `ItemEmprestavel` e `Emprestimo`) em um objeto mediador (`BibliotecaMediator`), reduzindo o acoplamento direto entre as classes.

## Arquitetura e Padrões Aplicados
* **GoF Mediator (Comportamental):** A interface `BibliotecaMediator` e sua implementação `SistemaBibliotecaMediator` atuam como uma torre de controle, coordenando empréstimos, renovações e devoluções sem que usuários e itens precisem alterar o estado uns dos outros diretamente.
* **GoF Decorator (Estrutural):** Encadeamento dinâmico de canais de notificação (`NotificacaoSMSDecorator`, `NotificacaoWhatsAppDecorator`, `NotificacaoLogDecorator`) sobre os serviços base (`NotificacaoConsole` e `NotificacaoEmail`).
* **SOLID - DIP (Inversão da Dependência):** Classes de alto nível dependem apenas das abstrações `ServicoNotificacao` e `BibliotecaMediator`, recebidas via injeção de dependência.
* **SOLID - LSP (Substituição de Liskov):** Segregação entre `ItemAcervo` (itens apenas para consulta local, como `Enciclopedia`) e `ItemEmprestavel` (`Livro` e `Revista`), garantindo segurança em tempo de compilação.

## Como Compilar e Executar
No terminal, dentro da raiz do projeto (`D:\PP-Pratica07`), execute:

```bash
javac -d bin src\biblioteca\*.java
java -cp bin biblioteca.Principal