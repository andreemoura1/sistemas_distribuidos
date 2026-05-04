package com.exemplo.compra.adapter.controller;

import com.exemplo.compra.domain.model.Compra;
import com.exemplo.compra.usecase.CalcularCompraUseCase;

import java.util.HashMap;
import java.util.Map;

public class CompraController {
    private final CalcularCompraUseCase useCase;

    public CompraController(CalcularCompraUseCase useCase) {
        this.useCase = useCase;
    }

    public Map<String, Object> calcularTotal(Map<String, Object> request) {
        Map<String, Object> response = new HashMap<>();

        try {
            Double valor = (Double) request.get("valor");
            String tipoCliente = (String) request.get("tipo_cliente");

            // O controller apenas delega para o Use Case
            Compra compra = useCase.executar(valor, tipoCliente);

            response.put("valor_original", compra.getValorOriginal());
            response.put("tipo_cliente", compra.getTipoCliente());
            response.put("valor_final", compra.getValorFinal());
            response.put("status_code", 200);

        } catch (IllegalArgumentException e) {
            response.put("erro", e.getMessage());
            response.put("status_code", 400);
        } catch (Exception e) {
            response.put("erro", "Erro interno: " + e.getMessage());
            response.put("status_code", 500);
        }

        return response;
    }
}
