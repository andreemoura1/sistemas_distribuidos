package com.exemplo.compra.domain.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CompraTest {

    @Test
    void deveLancarExcecaoQuandoValorOriginalForInvalido() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Compra(0.0, "NORMAL");
        });
        assertEquals("Valor da compra deve ser maior que zero.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            new Compra(null, "NORMAL");
        });
        assertEquals("Valor da compra deve ser maior que zero.", exception.getMessage());
    }

    @Test
    void deveCalcularValorFinalCorretamenteParaClienteNormalSemDescontoAdicional() {
        Compra compra = new Compra(50.0, "NORMAL");
        compra.calcularValorFinal(0.10, 0.05, 10.0, 100.0);
        assertEquals(50.0, compra.getValorFinal());
    }

    @Test
    void deveCalcularValorFinalCorretamenteParaClienteVIP() {
        Compra compra = new Compra(50.0, "VIP");
        compra.calcularValorFinal(0.10, 0.05, 10.0, 100.0);
        assertEquals(45.0, compra.getValorFinal()); // 50 * 0.9 = 45
    }

    @Test
    void deveCalcularValorFinalCorretamenteParaCompraAcimaDeCem() {
        Compra compra = new Compra(200.0, "NORMAL");
        compra.calcularValorFinal(0.10, 0.05, 10.0, 100.0);
        assertEquals(190.0, compra.getValorFinal()); // 200 * 0.95 = 190
    }

    @Test
    void deveCalcularValorFinalCorretamenteParaClienteVIPeCompraAcimaDeCem() {
        Compra compra = new Compra(200.0, "VIP");
        compra.calcularValorFinal(0.10, 0.05, 10.0, 100.0);
        // 200 * 0.9 (VIP) = 180
        // 180 * 0.95 (acima de 100) = 171
        assertEquals(171.0, compra.getValorFinal());
    }

    @Test
    void deveGarantirValorMinimoDeDez() {
        Compra compra = new Compra(5.0, "NORMAL");
        compra.calcularValorFinal(0.10, 0.05, 10.0, 100.0);
        assertEquals(10.0, compra.getValorFinal());
    }

    @Test
    void deveGarantirValorMinimoDeDezMesmoComDescontos() {
        Compra compra = new Compra(11.0, "VIP"); // 11 * 0.9 = 9.9
        compra.calcularValorFinal(0.10, 0.05, 10.0, 100.0);
        assertEquals(10.0, compra.getValorFinal());
    }
}
