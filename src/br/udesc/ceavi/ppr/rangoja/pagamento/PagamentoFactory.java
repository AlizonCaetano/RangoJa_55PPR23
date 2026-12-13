/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.udesc.ceavi.ppr.rangoja.pagamento;

/**
 *
 * @author Jessica
 */
public interface PagamentoFactory {

    ProcessadorPagamento criarProcessador();

    GeradorComprovante criarComprovante();

    ValidadorAntifraude criarAntifraude();
}
