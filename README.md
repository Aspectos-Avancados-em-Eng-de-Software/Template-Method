# Implementação do Padrão de Projeto:  Template Method

O Padrão Template Method (Método Modelo) é um padrão de projeto comportamental que define o esqueleto de um algoritmo em uma superclasse, mas permite que as subclasses redefinam certas etapas do algoritmo sem alterar a estrutura.

Este padrão é ideal para cenários onde há uma sequência de passos fixa para a execução de uma tarefa, mas a implementação de um ou mais desses passos varia entre as diferentes subclasses. Ele garante a consistência da estrutura do algoritmo (o "template") enquanto permite a flexibilidade nas partes variáveis.

## Cenário Aplicado: Processamento de Pedidos
Para esta implementação, foi escolhido o cenário de Processamento de Pedidos de E-commerce, onde o fluxo de validação e cálculo de valor final de um pedido varia conforme o tipo de cliente (Comum ou VIP).

Os componentes principais do padrão, adaptados ao cenário, são:
- **Classe Abstrata (ProcessadorDePedido):** Define o método modelo (processar()) que estabelece a ordem dos passos (cálculo, validação, relatório). Contém a lógica comum (calcularValorFinal() com implementação padrão) e o método primitivo abstrato (validarPedido())
- **Método Modelo (Template Method):** O método processar() na classe abstrata que define a sequência de execução
- **Métodos Primitivos (Primitive Operations):** Métodos abstratos como validarPedido() que as subclasses devem implementar
- **Métodos Concretos (Hook Methods):** Métodos como getTipoCliente() e a implementação padrão de calcularValorFinal() que podem ser sobrescritos pelas subclasses para adicionar ou modificar o comportamento
- **Classes Concretas (PedidoClienteComum, PedidoClienteVIP):** Implementam os métodos primitivos e sobrescrevem os métodos concretos para fornecer a lógica específica de cada tipo de cliente (diferentes regras de validação e aplicação de taxa/desconto)

### Estrutura do Projeto
O projeto foi organizado utilizando a estrutura padrão do Maven.

```
├──pom.xml
└──src/
    ├── main/java/padroescomportamentais/templatemethod/
    │   └── ProcessadorDePedido.java              # Classe Abstrata
    │   └── PedidoClienteComum.java               
    │   └── PedidoClienteVIP.java           
    │   └── PedidoEstadoPago.java               
    │   └── PedidoEstadoEmPreparacao.java               
    │   └── PedidoEstadoEnviado.java               
    │   └── PedidoEstadoEntregue.java               
    │   └── PedidoEstadoCancelado.java               
    └── test/java/padroescomportamentais/templatemethod/
        └── PedidoClienteComumTest.java  
        └── PedidoClienteVIPTest.java  
```

### Diagrama
![Diagrama Template_Method](diagrama_template_method.png)

### Tecnologias Utilizadas
- Java 11: Linguagem de programação principal.
- Maven 3.8+: Ferramenta de automação de build e gerenciamento de dependências.
- JUnit 5: Framework para a escrita e execução de testes unitários