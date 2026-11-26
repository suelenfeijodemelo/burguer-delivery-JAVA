
package com.delivery;

import java.math.BigDecimal;

public class ItemPedido {

    // Atributos
    private Produto produto;
    private int quantidade;

    // Construtor
    public ItemPedido(Produto produto, int quantidade) {

        if (produto == null) {
            throw new IllegalArgumentException("Produto não pode ser nulo.");
        }

        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero.");
        }

        if (!produto.isDisponivel()) {
            throw new IllegalArgumentException("Produto indisponível.");
        }

        this.produto = produto;
        this.quantidade = quantidade;
    }

    // Getters
    public Produto getProduto() {
        return produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    // Calcular subtotal
    public BigDecimal calcularSubtotal() {

        return produto.getPreco().multiply(
            BigDecimal.valueOf(quantidade)
        );

    }

    // Exibir item
    public void exibirItem() {

        System.out.println("Produto: " + produto.getNome());
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Preço unitário: R$ " + produto.getPreco());
        System.out.println("Subtotal: R$ " + calcularSubtotal());

    }

}
