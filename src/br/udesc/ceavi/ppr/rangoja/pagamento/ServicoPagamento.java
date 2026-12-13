/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.udesc.ceavi.ppr.rangoja.pagamento;

import java.math.BigDecimal;

/**
 *
 * @author Jessica
 */
public class ServicoPagamento {
    
    private final ProcessadorPagamento processador;
    private final GeradorComprovante comprovante;
    private final ValidadorAntifraude antifraude;

    public ServicoPagamento(PagamentoFactory factory) {
        this.processador = factory.criarProcessador();
        this.comprovante = factory.criarComprovante();
        this.antifraude = factory.criarAntifraude();
    }

    public String pagar(String numeroPedido, BigDecimal valor) {

        if (!antifraude.validar(numeroPedido, valor)) {
            return "Pagamento recusado pelo antifraude.";
        }

        String transacao = processador.processar(numeroPedido, valor);

        return comprovante.gerar(numeroPedido, valor, transacao);
    }
}
