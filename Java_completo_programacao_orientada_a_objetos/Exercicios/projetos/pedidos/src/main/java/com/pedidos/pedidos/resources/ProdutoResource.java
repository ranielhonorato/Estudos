package com.pedidos.pedidos.resources;

import com.pedidos.pedidos.entities.Produto;
import com.pedidos.pedidos.services.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/produtos")
public class ProdutoResource {

    @Autowired
    private ProdutoService produtoService;

    @GetMapping
    public ResponseEntity<List<Produto>> buscarTodosProdutos(){
        List<Produto> list = produtoService.buscarTodosProdutos();
        return ResponseEntity.ok().body(list);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Produto> buscarProdutoPorId(@PathVariable Long id){
        Produto obj = produtoService.buscarProdutoPorId(id);
        return ResponseEntity.ok().body(obj);
    }
}
