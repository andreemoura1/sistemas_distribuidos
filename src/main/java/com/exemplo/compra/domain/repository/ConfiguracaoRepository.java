package com.exemplo.compra.domain.repository;

public interface ConfiguracaoRepository {
    double getPercentualDescontoVip();
    double getPercentualDescontoAdicional();
    double getValorMinimoCompra();
    double getLimiteParaDescontoAdicional();
}
