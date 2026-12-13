/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.udesc.ceavi.ppr.rangoja.pagamento;

import java.math.BigDecimal;

/**
 *
 * @author User
 */
public class ProcessadorBancoDoVale implements ProcessadorPagamento {

    @Override
    public String processar(String numeroPedido, BigDecimal valor) {
        return "BANCODOVALE-" + numeroPedido;
    }
    
}
