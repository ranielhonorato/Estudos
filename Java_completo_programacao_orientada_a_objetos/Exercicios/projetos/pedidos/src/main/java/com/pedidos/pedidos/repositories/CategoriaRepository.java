package com.pedidos.pedidos.repositories;

import com.pedidos.pedidos.entities.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
