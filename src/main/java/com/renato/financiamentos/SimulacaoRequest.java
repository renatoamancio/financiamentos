package com.renato.financiamentos.dto;

import java.math.BigDecimal;

public class SimulacaoRequest {
    private BigDecimal valorInicial;
    private BigDecimal taxaJurosMensal;
    private Integer prazoMeses;

    // Construtor vazio obrigatório
    public SimulacaoRequest() {}

    // Getters e Setters
    public BigDecimal getValorInicial() {
        return valorInicial;
    }

    public void setValorInicial(BigDecimal valorInicial) {
        this.valorInicial = valorInicial;
    }

    public BigDecimal getTaxaJurosMensal() {
        return taxaJurosMensal;
    }

    public void setTaxaJurosMensal(BigDecimal taxaJurosMensal) {
        this.taxaJurosMensal = taxaJurosMensal;
    }

    public Integer getPrazoMeses() {
        return prazoMeses;
    }

    public void setPrazoMeses(Integer prazoMeses) {
        this.prazoMeses = prazoMeses;
    }
}
