package com.exemplo.compra.domain.model;

public class Compra {
    private final Double valorOriginal;
    private final String tipoCliente;
    private Double valorFinal;

    public Compra(Double valorOriginal, String tipoCliente) {
        this.valorOriginal = valorOriginal;
        this.tipoCliente = tipoCliente;
        validar();
    }

    private void validar() {
        if (valorOriginal == null || valorOriginal <= 0) {
            throw new IllegalArgumentException("Valor da compra deve ser maior que zero.");
        }
    }

    public void calcularValorFinal(double descontoVip, double descontoAdicional, double valorMinimo, double limiteDescontoAdicional) {
        double total = valorOriginal;

        // Regra: Cliente VIP recebe desconto
        if ("VIP".equalsIgnoreCase(tipoCliente)) {
            total = total * (1 - descontoVip);
        }

        // Regra: Compras acima do limite recebem desconto adicional
        if (valorOriginal > limiteDescontoAdicional) {
            total = total * (1 - descontoAdicional);
        }

        // Regra: O valor final não pode ser menor que o valor mínimo
        if (total < valorMinimo) {
            total = valorMinimo;
        }

        this.valorFinal = Math.round(total * 100.0) / 100.0;
    }

    public Double getValorOriginal() {
        return valorOriginal;
    }

    public String getTipoCliente() {
        return tipoCliente;
    }

    public Double getValorFinal() {
        return valorFinal;
    }
}
