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
public class ComprovanteBancoDoVale implements GeradorComprovante {

    @Override
    public String gerar(String numeroPedido, BigDecimal valor, String codigoTransacao) {
        
        if (!codigoTransacao.startsWith("BANCODOVALE-")) {
            throw new IllegalArgumentException("Transacao incompativel com BancoDoVale.");
        }

        return "Comprovante BancoDoVale"
                + "\nPedido: " + numeroPedido
                + "\nValor: R$ " + valor
                + "\nTransacao: " + codigoTransacao;
    }
}        
