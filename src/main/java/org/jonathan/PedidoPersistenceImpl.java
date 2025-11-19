package org.jonathan;

public class PedidoPersistenceImpl implements PedidoPersistence{

    public void salvarNoBancoDeDados(Pedido pedido, double valorFinal){
        System.out.println("Pedido " + pedido.getId() + " finalizado (Valor: R$" + valorFinal + ") e salvo no BD.");
    }

    @Override
    public void enviarConfirmacaoPorEmail(String email, String idPedido) {
        System.out.println("Email de confirmação enviado para: " + email + " | Pedido: " + idPedido);

    }


}
