
package com.delivery;

import java.math.BigDecimal;




public class Produto {

    // Atributos
    private String nome;
    private String descricao;
    private BigDecimal preco;
    private String categoria;
    private boolean disponivel;

    // Construtor
    public Produto(String nome, String descricao,
                   BigDecimal preco, String categoria) {
    	if (preco == null || preco.compareTo(BigDecimal.ZERO) < 0) {
    	    throw new IllegalArgumentException(
    	        "O preço não pode ser nulo ou negativo."
    	    );
    	}
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.categoria = categoria;
        this.disponivel = true;
    }
    
    public Produto(
           ) {
	
}

    // Getters
    public String getNome() {
        return nome;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public String getCategoria() {
        return categoria;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    // Atualizar disponibilidade
    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }
    
    
    // Alterar disponibilidade - por padrão true, senao false
    public void consultarDisponibilidade() {

    	if (disponivel) {
    	    System.out.println("Produto disponível");
    	} else {
    	    System.out.println("Produto indisponível");
    	}

    }

    // Exibir produto
    public void exibirProduto() {
        System.out.println("Produto: " + nome);
        System.out.println("Descrição: " + descricao);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Categoria: " + categoria);
    }
}
	


