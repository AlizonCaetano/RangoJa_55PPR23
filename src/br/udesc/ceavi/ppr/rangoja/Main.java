package br.udesc.ceavi.ppr.rangoja;

import br.udesc.ceavi.ppr.rangoja.config.ConfiguracaoPlataforma;
import br.udesc.ceavi.ppr.rangoja.config.GeradorIdPedido;
import br.udesc.ceavi.ppr.rangoja.console.DemonstracaoE1;
import br.udesc.ceavi.ppr.rangoja.console.MenuConsole;
import br.udesc.ceavi.ppr.rangoja.factory.PedidoAppFactory;
import br.udesc.ceavi.ppr.rangoja.factory.PedidoDeliveryFactory;
import br.udesc.ceavi.ppr.rangoja.factory.PedidoFactory;
import br.udesc.ceavi.ppr.rangoja.factory.PedidoPresencialFactory;
import br.udesc.ceavi.ppr.rangoja.factory.PedidoTelefoneFactory;
import br.udesc.ceavi.ppr.rangoja.pagamento.BancoDoValeFactory;
import br.udesc.ceavi.ppr.rangoja.pagamento.PagFacilFactory;
import br.udesc.ceavi.ppr.rangoja.pagamento.PagamentoFactory;

import java.util.LinkedHashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        System.out.println("Olá, RangoJá!");

        ConfiguracaoPlataforma config = ConfiguracaoPlataforma.getInstance();
        GeradorIdPedido gerador = GeradorIdPedido.getInstance();
        boolean configUnica = config == ConfiguracaoPlataforma.getInstance();
        boolean geradorUnico = gerador == GeradorIdPedido.getInstance();

        Map<String, PedidoFactory> canais = new LinkedHashMap<>();
        canais.put("Balcão", new PedidoPresencialFactory(gerador, "1"));
        canais.put("Delivery", new PedidoDeliveryFactory(gerador));
        canais.put("App", new PedidoAppFactory(gerador));
        canais.put("Telefone", new PedidoTelefoneFactory(gerador, config));

        Map<String, PagamentoFactory> provedores = new LinkedHashMap<>();
        provedores.put("PagFacil", new PagFacilFactory());
        provedores.put("BancoDoVale", new BancoDoValeFactory());

        Map<String, Runnable> modos = new LinkedHashMap<>();
        modos.put("demo", () -> new DemonstracaoE1(config, gerador, configUnica, geradorUnico).executar());
        modos.put("menu", () -> new MenuConsole(config, gerador, configUnica, geradorUnico, canais, provedores).executar());

        String modo = args.length > 0 ? args[0] : "menu";
        modos.getOrDefault(modo, modos.get("menu")).run();
    }
}
