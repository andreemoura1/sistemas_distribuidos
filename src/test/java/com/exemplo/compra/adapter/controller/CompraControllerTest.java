package com.exemplo.compra.adapter.controller;

import com.exemplo.compra.domain.model.Compra;
import com.exemplo.compra.usecase.CalcularCompraUseCase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

public class CompraControllerTest {

    private CalcularCompraUseCase calcularCompraUseCase;
    private CompraController compraController;

    @BeforeEach
    void setUp() {
        calcularCompraUseCase = Mockito.mock(CalcularCompraUseCase.class);
        compraController = new CompraController(calcularCompraUseCase);
    }

    @Test
    void deveRetornarSucessoQuandoCalculoForValido() {
        Double valorOriginal = 150.0;
        String tipoCliente = "VIP";
        Double valorFinalEsperado = 128.25; // Exemplo de valor calculado

        Compra compraMock = new Compra(valorOriginal, tipoCliente);
        compraMock.calcularValorFinal(0.10, 0.05, 10.0, 100.0); // Simula o cálculo

        when(calcularCompraUseCase.executar(valorOriginal, tipoCliente)).thenReturn(compraMock);

        Map<String, Object> request = new HashMap<>();
        request.put("valor", valorOriginal);
        request.put("tipo_cliente", tipoCliente);

        Map<String, Object> response = compraController.calcularTotal(request);

        assertNotNull(response);
        assertEquals(200, response.get("status_code"));
        assertEquals(valorOriginal, response.get("valor_original"));
        assertEquals(tipoCliente, response.get("tipo_cliente"));
        assertEquals(valorFinalEsperado, response.get("valor_final"));
    }

    @Test
    void deveRetornarErroQuandoValorForInvalido() {
        Double valorOriginal = 0.0;
        String tipoCliente = "NORMAL";

        when(calcularCompraUseCase.executar(valorOriginal, tipoCliente))
                .thenThrow(new IllegalArgumentException("Valor da compra deve ser maior que zero."));

        Map<String, Object> request = new HashMap<>();
        request.put("valor", valorOriginal);
        request.put("tipo_cliente", tipoCliente);

        Map<String, Object> response = compraController.calcularTotal(request);

        assertNotNull(response);
        assertEquals(400, response.get("status_code"));
        assertEquals("Valor da compra deve ser maior que zero.", response.get("erro"));
    }

    @Test
    void deveRetornarErroInternoParaExcecoesNaoEsperadas() {
        Double valorOriginal = 100.0;
        String tipoCliente = "NORMAL";

        when(calcularCompraUseCase.executar(valorOriginal, tipoCliente))
                .thenThrow(new RuntimeException("Erro inesperado no use case."));

        Map<String, Object> request = new HashMap<>();
        request.put("valor", valorOriginal);
        request.put("tipo_cliente", tipoCliente);

        Map<String, Object> response = compraController.calcularTotal(request);

        assertNotNull(response);
        assertEquals(500, response.get("status_code"));
        assertTrue(response.get("erro").toString().contains("Erro interno"));
    }
}
