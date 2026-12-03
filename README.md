# Central de Chamados de TI

Sistema desenvolvido em **Java** para simular o gerenciamento de chamados de suporte técnico de TI. O projeto permite cadastrar, consultar, atualizar e finalizar chamados, aplicando conceitos de Programação Orientada a Objetos e estruturas de dados.

## Funcionalidades

- **Cadastro de chamados:** registra novos chamados com título, descrição, prioridade e categoria.
- **Listagem de chamados:** exibe todos os chamados cadastrados.
- **Busca por ID:** permite localizar um chamado específico por seu identificador.
- **Atualização de chamados:** permite alterar a prioridade, categoria e status.
- **Finalização de chamados:** altera o status de um chamado para concluído.
- **Validação de entradas:** impede entradas numéricas inválidas e campos de texto vazios.
- **Regras de negócio:** impede a atualização de chamados já concluídos.

## Tecnologias utilizadas

- Java
- IntelliJ IDEA

## Conceitos praticados

- Programação Orientada a Objetos (POO)
- Classes, objetos e encapsulamento
- Enums
- ArrayList
- Métodos e modularização
- Estruturas condicionais e de repetição
- Tratamento de exceções (`try-catch`)
- Validação de dados

## Como executar

1. Clone este repositório:

   ```bash
   git clone https://github.com/SEU-USUARIO/central-chamados-ti.git
   ```

2. Abra o projeto em uma IDE compatível com Java, como o IntelliJ IDEA.
3. Certifique-se de que o JDK esteja instalado e configurado.
4. Execute o arquivo `Main.java`.
5. Interaja com o sistema pelo terminal.

## Observações

Os chamados são armazenados em memória utilizando `ArrayList`. Portanto, os dados cadastrados não são mantidos após o encerramento do programa.

---

Projeto desenvolvido com o objetivo de praticar Java e consolidar conceitos fundamentais de desenvolvimento de software.