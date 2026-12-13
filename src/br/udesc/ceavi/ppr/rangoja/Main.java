import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class Main {

    private static final NumberFormat REAL = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));

    public static void main(String[] args) {
        System.out.println("Olá, RangoJá!");

        ConfiguracaoPlataforma config = ConfiguracaoPlataforma.getInstance();
        GeradorIdPedido gerador = GeradorIdPedido.getInstance();
        System.out.println("Taxa de serviço: " + REAL.format(config.getTaxaServico())
                + " | Raio máximo: " + config.getRaioMaximoKm() + " km");

        Restaurante restaurante = new Restaurante("R1", "Lanchonete do Vale", "Centro, Ibirama - SC");
        ItemCardapio xBurger = new ItemCardapio(
                "X-Burger",
                "Pão, hambúrguer, queijo e salada",
                new BigDecimal("24.50"),
                "Lanches",
                15
        );
        restaurante.adicionarItem(xBurger);

        Cliente cliente = new Cliente("C1", "Ana Silva", "(47) 99999-0000", "Rua XV de Novembro, 100");
        Pedido pedido = cliente.fazerPedido(gerador.proximoId(), restaurante, List.of(xBurger));

        Entregador entregador = new Entregador("E1", "Carlos", "Moto", true);
        entregador.aceitarEntrega(pedido);
        System.out.println("Pedido " + pedido.getNumero() + " | Subtotal: " + REAL.format(pedido.getSubtotal()));

        Pedido segundoPedido = cliente.fazerPedido(gerador.proximoId(), restaurante, List.of(xBurger));
        System.out.println("Pedido " + segundoPedido.getNumero() + " | Subtotal: " + REAL.format(segundoPedido.getSubtotal()));
    }
}