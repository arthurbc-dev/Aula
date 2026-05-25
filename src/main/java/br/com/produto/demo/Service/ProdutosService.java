package br.com.produto.demo.Service;

import br.com.produto.demo.model.ProdutosModel;

import java.util.ArrayList;
import java.util.List;

public class ProdutosService {
    private List<ProdutosModel> produtos = new ArrayList<>();

    public ProdutosService(){
        produtos.add(new ProdutosModel("Notebook",6000));
        produtos.add(new ProdutosModel("Mouse",3000));
        produtos.add(new ProdutosModel("Notebook",6000));
    }
    public List<ProdutosModel> listarProduto(){
        return produtos;
    }
    public ProdutosModel adcionar(ProdutosModel produtosModel){
        produtos.add(produtosModel);
        return produtosModel;
    }
}