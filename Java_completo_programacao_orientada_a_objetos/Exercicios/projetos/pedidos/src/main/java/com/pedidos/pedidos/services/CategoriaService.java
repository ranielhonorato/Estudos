package com.pedidos.pedidos.services;

import com.pedidos.pedidos.entities.Categoria;
import com.pedidos.pedidos.repositories.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository repository;

    public List<Categoria> buscarTodos(){
        return repository.findAll();
    }

    public Categoria buscarPorId(Long id){
        Optional<Categoria> obj = repository.findById(id);
        return obj.get();
    }
}
