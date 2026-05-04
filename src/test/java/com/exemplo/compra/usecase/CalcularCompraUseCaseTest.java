package com.exemplo.compra.usecase;

import com.exemplo.compra.domain.model.Compra;
import com.exemplo.compra.domain.repository.ConfiguracaoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

public class CalcularCompraUseCaseTest {

    private ConfiguracaoRepository configuracaoRepository;
    private CalcularCompraUseCase calcularCompraUseCase;

    @BeforeEach
    void setUp() {
        configuracaoRepository = Mockito.mock(ConfiguracaoRepository.class);
        when(configuracaoRepository.getPercentualDescontoVip()).thenReturn(0.10);
        when(configuracaoRepository.getPercentualDescontoAdicional()).thenReturn(0.05);
        when(configuracaoRepository.getValorMinimoCompra()).thenReturn(10.0);
        when(configuracaoRepository.getLimiteParaDescontoAdicional()).thenReturn(100.0);

        calcularCompraUseCase = new CalcularCompraUseCase(configuracaoRepository);
    }

    @Test
    void deveCalcularCompraParaClienteNormal() {
        Compra compra = calcularCompraUseCase.executar(50.0, "NORMAL");
        assertNotNull(compra);
        assertEquals(50.0, compra.getValorOriginal());
        assertEquals("NORMAL", compra.getTipoCliente());
        assertEquals(50.0, compra.getValorFinal());
    }

    @Test
    void deveCalcularCompraParaClienteVIP() {
        Compra compra = calcularCompraUseCase.executar(50.0, "VIP");
        assertNotNull(compra);
        assertEquals(50.0, compra.getValorOriginal());
        assertEquals("VIP", compra.getTipoCliente());
        assertEquals(45.0, compra.getValorFinal()); // 50 * 0.9 = 45
    }

    @Test
    void deveCalcularCompraParaCompraAcimaDeCem() {
        Compra compra = calcularCompraUseCase.executar(200.0, "NORMAL");
        assertNotNull(compra);
        assertEquals(200.0, compra.getValorOriginal());
        assertEquals("NORMAL", compra.getTipoCliente());
        assertEquals(190.0, compra.getValorFinal()); // 200 * 0.95 = 190
    }

    @Test
    void deveCalcularCompraParaClienteVIPeAcimaDeCem() {
        Compra compra = calcularCompraUseCase.executar(200.0, "VIP");
        assertNotNull(compra);
        assertEquals(200.0, compra.getValorOriginal());
        assertEquals("VIP", compra.getTipoCliente());
        assertEquals(171.0, compra.getValorFinal()); // 200 * 0.9 * 0.95 = 171
    }

    @Test
    void deveGarantirValorMinimo() {
        Compra compra = calcularCompraUseCase.executar(5.0, "NORMAL");
        assertNotNull(compra);
        assertEquals(5.0, compra.getValorOriginal());
        assertEquals("NORMAL", compra.getTipoCliente());
        assertEquals(10.0, compra.getValorFinal());
    }

    @Test
    void deveLancarExcecaoParaValorInvalido() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calcularCompraUseCase.executar(0.0, "NORMAL");
        });
        assertEquals("Valor da compra deve ser maior que zero.", exception.getMessage());
    }
}
