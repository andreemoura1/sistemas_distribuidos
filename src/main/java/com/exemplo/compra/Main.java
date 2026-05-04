package com.exemplo.compra;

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

        // Exemplo de requisição 2: Cliente Normal, compra baixa
        Map<String, Object> request2 = new HashMap<>();
        request2.put("valor", 50.0);
        request2.put("tipo_cliente", "NORMAL");
        Map<String, Object> response2 = compraController.calcularTotal(request2);
        System.out.println("Compra 2 (NORMAL, 50.0): " + response2);

        // Exemplo de requisição 3: Valor abaixo do mínimo
        Map<String, Object> request3 = new HashMap<>();
        request3.put("valor", 5.0);
        request3.put("tipo_cliente", "NORMAL");
        Map<String, Object> response3 = compraController.calcularTotal(request3);
        System.out.println("Compra 3 (NORMAL, 5.0): " + response3);

        // Exemplo de requisição 4: Valor inválido
        Map<String, Object> request4 = new HashMap<>();
        request4.put("valor", 0.0);
        request4.put("tipo_cliente", "NORMAL");
        Map<String, Object> response4 = compraController.calcularTotal(request4);
        System.out.println("Compra 4 (NORMAL, 0.0): " + response4);
    }
}
