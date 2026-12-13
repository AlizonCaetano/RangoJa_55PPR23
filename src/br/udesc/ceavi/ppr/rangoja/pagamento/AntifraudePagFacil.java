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
public class AntifraudePagFacil implements ValidadorAntifraude {

    @Override
    public boolean validar(String numeroPedido, BigDecimal valor) {
        return valor.compareTo(BigDecimal.ZERO) > 0 && valor.compareTo(new BigDecimal("500.00")) <= 0;
    }
}

