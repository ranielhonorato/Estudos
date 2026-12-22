package com.pedidos.pedidos.repositories;

import com.pedidos.pedidos.entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<Usuario, Long> {

}