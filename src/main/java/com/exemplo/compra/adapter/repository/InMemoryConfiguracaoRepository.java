package com.exemplo.compra.adapter.repository;

import com.exemplo.compra.domain.repository.ConfiguracaoRepository;

public class InMemoryConfiguracaoRepository implements com.exemplo.compra.domain.repository.ConfiguracaoRepository {
    
    @Override
    public double getPercentualDescontoVip() {
        return 0.10; // 10%
    }

    @Override
    public double getPercentualDescontoAdicional() {
        return 0.05; // 5%
    }

    @Override
    public double getValorMinimoCompra() {
        return 10.0;
    }

    @Override
    public double getLimiteParaDescontoAdicional() {
        return 100.0;
    }
}
