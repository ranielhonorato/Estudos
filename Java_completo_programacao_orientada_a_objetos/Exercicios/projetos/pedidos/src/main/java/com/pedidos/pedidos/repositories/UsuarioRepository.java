package com.pedidos.pedidos.repositories;

import com.pedidos.pedidos.entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

}