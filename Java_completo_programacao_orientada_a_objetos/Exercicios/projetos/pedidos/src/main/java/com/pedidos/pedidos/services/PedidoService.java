package com.pedidos.pedidos.services;

import com.pedidos.pedidos.entities.Pedido;
import com.pedidos.pedidos.repositories.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PedidoService {
    @Autowired
    private PedidoRepository repository;

    public List<Pedido> buscarTodos(){
        return repository.findAll();
    }

    public Pedido buscarPorId(Long id){
        Optional<Pedido> obj = repository.findById(id);
        return obj.get();
    }
}
