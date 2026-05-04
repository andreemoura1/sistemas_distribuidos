package com.exemplo.compra.usecase;

import com.exemplo.compra.domain.model.Compra;
import com.exemplo.compra.domain.repository.ConfiguracaoRepository;

public class CalcularCompraUseCase {
    private final ConfiguracaoRepository repository;

    public CalcularCompraUseCase(ConfiguracaoRepository repository) {
        this.repository = repository;
    }

    public Compra executar(Double valor, String tipoCliente) {
        // Instancia o domínio (validações ocorrem no construtor)
        Compra compra = new Compra(valor, tipoCliente);

        // Busca configurações no repository
        double descontoVip = repository.getPercentualDescontoVip();
        double descontoAdicional = repository.getPercentualDescontoAdicional();
        double valorMinimo = repository.getValorMinimoCompra();
        double limiteAdicional = repository.getLimiteParaDescontoAdicional();

        // Chama o método de cálculo no domínio
        compra.calcularValorFinal(descontoVip, descontoAdicional, valorMinimo, limiteAdicional);

        return compra;
    }
}
