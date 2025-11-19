package org.jonathan;

public class ProcessadorPedido {

    PedidoPersistence pedidoPersistence = new PedidoPersistenceImpl();


    public double processar(Pedido pedido) throws Exception {
        if (pedido.getQuantidadeItens() > 100) {
            throw new Exception("Estoque insuficiente para a quantidade solicitada.");
        }
        double frete = 0.0;
        if (pedido.getValorTotal() < 500.00) {
            frete = 50.00;
        } else {
            frete = 0.0; // Frete grátis
        }
        double impostos = pedido.getValorTotal() * 0.15; // 15% de imposto fixo
        double valorFinal = pedido.getValorTotal() + frete + impostos;
        pedido.setPago(true);
        pedidoPersistence.salvarNoBancoDeDados(pedido, valorFinal);
        pedidoPersistence.enviarConfirmacaoPorEmail(pedido.getEmailCliente(), pedido.getId());
        return valorFinal;
    }
}
