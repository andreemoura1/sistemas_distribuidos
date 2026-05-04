# Refatoração de Código com Arquitetura Limpa

Este projeto demonstra a refatoração de um código "spaghetti" para uma arquitetura mais organizada, seguindo os princípios da Arquitetura Limpa. O objetivo é separar as responsabilidades entre as camadas de **Domínio**, **Use Case**, **Repository** e **Controller** para um sistema de cálculo de valor final de compra.

## Regras de Negócio Implementadas

O sistema calcula o valor final de uma compra com base nas seguintes regras:

*   **Cliente VIP**: Recebe 10% de desconto.
*   **Compras acima de R$ 100**: Recebem um desconto adicional de 5%.
*   **Valor Mínimo**: O valor final da compra não pode ser menor que R$ 10.

## Estrutura do Projeto

O projeto está organizado nas seguintes camadas:

*   **`domain`**: Contém as entidades de negócio (`Compra`) e as interfaces de repositório (`ConfiguracaoRepository`). As regras de negócio e validações estão encapsuladas na classe `Compra`.
*   **`usecase`**: Contém a lógica de aplicação (`CalcularCompraUseCase`), que orquestra a execução das operações, buscando configurações e interagindo com o domínio.
*   **`adapter`**:
    *   **`controller`**: Responsável por receber as requisições, chamar o `usecase` e retornar a resposta. Não contém regras de negócio.
    *   **`repository`**: Implementações concretas das interfaces de repositório definidas no domínio. Neste exemplo, `InMemoryConfiguracaoRepository` fornece as configurações de desconto.

## Como Executar

Este projeto utiliza Maven para gerenciamento de dependências e build. Para compilar e executar os testes, siga os passos:

1.  **Navegue até o diretório raiz do projeto:**

    ```bash
    cd clean_arch_refactoring
    ```

2.  **Compile o projeto:**

    ```bash
    mvn clean install
    ```

3.  **Execute os testes:**

    ```bash
    mvn test
    ```

## Diagrama de Arquitetura

```mermaid
graph TD
    A[Controller] --> B(Use Case)
    B --> C{Domain}
    B --> D[Repository Interface]
    D --> E[Repository Implementation]
    C --> D
```

## Exemplo de Uso (Controller)

```java
import com.exemplo.compra.adapter.controller.CompraController;
import com.exemplo.compra.adapter.repository.InMemoryConfiguracaoRepository;
import com.exemplo.compra.usecase.CalcularCompraUseCase;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        // Injeção de dependências (manual para este exemplo)
        InMemoryConfiguracaoRepository configRepo = new InMemoryConfiguracaoRepository();
        CalcularCompraUseCase calcularCompraUseCase = new CalcularCompraUseCase(configRepo);
        CompraController compraController = new CompraController(calcularCompraUseCase);

        // Exemplo de requisição 1: Cliente VIP, compra alta
        Map<String, Object> request1 = new HashMap<>();
        request1.put("valor", 200.0);
        request1.put("tipo_cliente", "VIP");
        Map<String, Object> response1 = compraController.calcularTotal(request1);
        System.out.println("Compra 1 (VIP, 200.0): " + response1);
        // Esperado: valor_final ~171.0

        // Exemplo de requisição 2: Cliente Normal, compra baixa
        Map<String, Object> request2 = new HashMap<>();
        request2.put("valor", 50.0);
        request2.put("tipo_cliente", "NORMAL");
        Map<String, Object> response2 = compraController.calcularTotal(request2);
        System.out.println("Compra 2 (NORMAL, 50.0): " + response2);
        // Esperado: valor_final ~50.0

        // Exemplo de requisição 3: Valor abaixo do mínimo
        Map<String, Object> request3 = new HashMap<>();
        request3.put("valor", 5.0);
        request3.put("tipo_cliente", "NORMAL");
        Map<String, Object> response3 = compraController.calcularTotal(request3);
        System.out.println("Compra 3 (NORMAL, 5.0): " + response3);
        // Esperado: valor_final ~10.0

        // Exemplo de requisição 4: Valor inválido
        Map<String, Object> request4 = new HashMap<>();
        request4.put("valor", 0.0);
        request4.put("tipo_cliente", "NORMAL");
        Map<String, Object> response4 = compraController.calcularTotal(request4);
        System.out.println("Compra 4 (NORMAL, 0.0): " + response4);
        // Esperado: erro "Valor da compra deve ser maior que zero."
    }
}
```
