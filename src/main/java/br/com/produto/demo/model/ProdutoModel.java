package br.com.produto.demo.model;


public class ProdutosModel {
    private Long id;
    private String nome;
    private Double preco;

    public ProdutosModel(){

    }

    public ProdutosModel(String nome,Double preco){
        this.nome = nome;
        this.preco = preco;
    }

}
