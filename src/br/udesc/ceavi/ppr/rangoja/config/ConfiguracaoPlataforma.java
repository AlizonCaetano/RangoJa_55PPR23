package br.udesc.ceavi.ppr.rangoja.config;

import java.math.BigDecimal;

public class ConfiguracaoPlataforma {

    private static final ConfiguracaoPlataforma INSTANCIA = new ConfiguracaoPlataforma();
    private final BigDecimal taxaServico;
    private final BigDecimal raioMaximoKm;
    private final BigDecimal taxaAtendimentoTelefone;

    private ConfiguracaoPlataforma() {
        this.taxaServico = new BigDecimal("2.00");
        this.raioMaximoKm = new BigDecimal("8");
        this.taxaAtendimentoTelefone = new BigDecimal("3.00");
    }

    public static ConfiguracaoPlataforma getInstance() { return INSTANCIA; }

    public BigDecimal getTaxaServico()              { return taxaServico; }
    public BigDecimal getRaioMaximoKm()             { return raioMaximoKm; }
    public BigDecimal getTaxaAtendimentoTelefone()  { return taxaAtendimentoTelefone; }
}
