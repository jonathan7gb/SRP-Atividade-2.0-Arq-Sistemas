package org.jonathan;

public interface PedidoPersistence {

    void salvarNoBancoDeDados(Pedido pedido, double valorFinal);
    void enviarConfirmacaoPorEmail(String email, String idPedido);

}
