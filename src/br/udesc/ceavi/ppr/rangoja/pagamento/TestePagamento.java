/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.udesc.ceavi.ppr.rangoja.pagamento;

import java.math.BigDecimal;

public class TestePagamento {

    public static void main(String[] args) {

        PagamentoFactory fabrica1 = new PagFacilFactory();
        PagamentoFactory fabrica2 = new BancoDoValeFactory();

        ServicoPagamento servico1 = new ServicoPagamento(fabrica1);
        ServicoPagamento servico2 = new ServicoPagamento(fabrica2);

        System.out.println("=== TESTE PAGFACIL ===");

        System.out.println(servico1.pagar(
                "PED-000001", new BigDecimal("50.00")));

        System.out.println("\n=== TESTE BANCODOVALE ===");

        System.out.println(servico2.pagar(
                "PED-000002", new BigDecimal("80.00")));

        System.out.println("\n=== TESTE ANTIFRAUDE PAGFACIL ===");

        System.out.println(servico1.pagar(
                "PED-000003", new BigDecimal("750.00")));

        System.out.println("\n=== TESTE ANTIFRAUDE BANCODOVALE ===");

        System.out.println(servico2.pagar(
                "PED-000004", new BigDecimal("750.00")));
    
    System.out.println("\n=== TESTE DE COMPATIBILIDADE ===");

try {
    GeradorComprovante comprovante =
            fabrica1.criarComprovante();

    System.out.println(comprovante.gerar(
            "PED-000005",
            new BigDecimal("50.00"),
            "BANCODOVALE-PED-000005"));

} catch (IllegalArgumentException e) {
    System.out.println(e.getMessage());
}
    
    }
}
