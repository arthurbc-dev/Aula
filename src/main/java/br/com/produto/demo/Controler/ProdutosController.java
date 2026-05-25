package br.com.produto.demo.Controler;

import br.com.produto.demo.Service.ProdutosService;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

public class ProdutosController {
    private  final ProdutosService produtosService;

    public ProdutosService(ProdutosService service){
        this.service = service;
    }

}
