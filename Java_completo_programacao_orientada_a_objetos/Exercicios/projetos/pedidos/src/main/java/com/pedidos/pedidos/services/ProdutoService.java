package com.pedidos.pedidos.services;

import com.pedidos.pedidos.entities.Produto;
import com.pedidos.pedidos.repositories.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {
    @Autowired
    private ProdutoRepository produtoRepository;

    public List<Produto> buscarTodosProdutos(){
        return produtoRepository.findAll();
    }

    public Produto buscarProdutoPorId(Long id){
        Optional<Produto> obj = produtoRepository.findById(id);
        return obj.get();
    }
}
