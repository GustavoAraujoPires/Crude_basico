package com.gustavo.produto.DTO;

public class produtoDTO {

    private String name;
    private Double preco;

    public produtoDTO(){}

    public produtoDTO(String name, Double preco) {
        this.name = name;
        this.preco = preco;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }
}
