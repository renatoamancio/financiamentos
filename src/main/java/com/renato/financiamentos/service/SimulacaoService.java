package com.renato.financiamentos.service;

import com.renato.financiamentos.model.MemoriaCalculo;
import com.renato.financiamentos.model.Simulacao;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import io.quarkus.hibernate.orm.panache.PanacheRepository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class SimulacaoService implements PanacheRepository<Simulacao> {

    @Transactional
    public Simulacao criarSimulacao(BigDecimal valorInicial, BigDecimal taxaJurosMensal, Integer prazoMeses) {
        Simulacao simulacao = new Simulacao();
        simulacao.setValorInicial(valorInicial);
        simulacao.setTaxaJurosMensal(taxaJurosMensal);
        simulacao.setPrazoMeses(prazoMeses);

        BigDecimal taxa = taxaJurosMensal.divide(BigDecimal.valueOf(100), 10, RoundingMode.HALF_UP);
        BigDecimal saldo = valorInicial;

        List<MemoriaCalculo> memoria = new ArrayList<>();

        for (int mes = 1; mes <= prazoMeses; mes++) {
            BigDecimal juros = saldo.multiply(taxa).setScale(2, RoundingMode.HALF_UP);
            BigDecimal saldoFinal = saldo.add(juros).setScale(2, RoundingMode.HALF_UP);

            MemoriaCalculo mc = new MemoriaCalculo();
            mc.setMes(mes);
            mc.setSaldoInicial(saldo);
            mc.setJuros(juros);
            mc.setSaldoFinal(saldoFinal);
            mc.setSimulacao(simulacao);

            memoria.add(mc);
            saldo = saldoFinal;
        }

        simulacao.setValorFinal(saldo);
        simulacao.setTotalJuros(saldo.subtract(valorInicial).setScale(2, RoundingMode.HALF_UP));
        simulacao.setMemoria(memoria);

        persist(simulacao);
        return simulacao;
    }

    public Simulacao buscarPorId(Long id) {
        return findById(id);
    }
}