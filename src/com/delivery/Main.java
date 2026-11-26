
package com.delivery;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {

        // =========================
        // CADASTRO DOS PRODUTOS
        // =========================

        Produto hamburguer = new Produto(
            "X-Bacon",
            "Pão, carne, queijo e bacon",
            new BigDecimal("23.00"),
            "Hambúrguer"
        );

        Produto bebida = new Produto(
            "Coca-Cola",
            "Refrigerante lata 350ml",
            new BigDecimal("6.00"),
            "Bebida"
        );

        bebida.setDisponivel(false);

        Produto porcao = new Produto(
            "Batata Frita",
            "Porção de batatas fritas",
            new BigDecimal("12.00"),
            "Acompanhamento"
        );


        // =========================
        // EXIBINDO O CARDÁPIO
        // =========================

        System.out.println("===== CARDÁPIO =====");

        System.out.println("\n--- PRODUTO 1 ---");
        hamburguer.exibirProduto();
        hamburguer.consultarDisponibilidade();

        System.out.println("\n--- PRODUTO 2 ---");
        bebida.exibirProduto();
        bebida.consultarDisponibilidade();

        System.out.println("\n--- PRODUTO 3 ---");
        porcao.exibirProduto();
        porcao.consultarDisponibilidade();


        // =========================
        // CRIANDO O PEDIDO
        // =========================

        Pedido pedido = new Pedido();


        // =========================
        // ADICIONANDO PRODUTOS
        // =========================

        ItemPedido item1 = new ItemPedido(hamburguer, 2);
        ItemPedido item2 = new ItemPedido(porcao, 1);
      //  ItemPedido item3 = new ItemPedido(bebida, 5);

        pedido.adicionarItem(item1);
        pedido.adicionarItem(item2);
      //  pedido.adicionarItem(item3);


        // =========================
        // EXIBINDO O PEDIDO
        // =========================


        pedido.exibirPedido();

    }

}
