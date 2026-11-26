
package com.delivery;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Pedido {

    // Atributos
    private List<ItemPedido> itens;

    // Construtor
    public Pedido() {
        this.itens = new ArrayList<>();
    }

    // Adicionar item ao pedido
    public void adicionarItem(ItemPedido item) {

        if (item == null) {
            throw new IllegalArgumentException("Item não pode ser nulo.");
        }

        itens.add(item);

    }

    // Calcular valor total
    public BigDecimal calcularTotal() {

        BigDecimal total = BigDecimal.ZERO;

        for (ItemPedido item : itens) {

            total = total.add(item.calcularSubtotal());

        }

        return total;
    }

    // Exibir pedido
    public void exibirPedido() {
    	if (itens.isEmpty()) {
    	    System.out.println("O pedido está vazio.");
    	    return;
    	}
        System.out.println("===== RESUMO DO PEDIDO =====");

        for (ItemPedido item : itens) {

            System.out.println("----------------------------");
            item.exibirItem();

        }

        System.out.println("----------------------------");
        System.out.println("TOTAL: R$ " + calcularTotal());

    }

}
