package com.pedidos.pedidos.repositories;

import com.pedidos.pedidos.entities.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
