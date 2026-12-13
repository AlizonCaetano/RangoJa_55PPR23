/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.udesc.ceavi.ppr.rangoja.pagamento;

import java.math.BigDecimal;

/**
 *
 * @author Jessica
 */
public interface ValidadorAntifraude {

    boolean validar(String numeroPedido, BigDecimal valor);
}