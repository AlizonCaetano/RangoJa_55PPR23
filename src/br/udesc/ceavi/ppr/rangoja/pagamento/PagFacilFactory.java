/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.udesc.ceavi.ppr.rangoja.pagamento;

/**
 *
 * @author Jessica
 */
public class PagFacilFactory implements PagamentoFactory {

    @Override
    public ProcessadorPagamento criarProcessador() {
        return new ProcessadorPagFacil();
    }

    @Override
    public GeradorComprovante criarComprovante() {
        return new ComprovantePagFacil();
    }

    @Override
    public ValidadorAntifraude criarAntifraude() {
        return new AntifraudePagFacil();
    }
    
}
