package com.pedidos.pedidos.resources;

import com.pedidos.pedidos.entities.Usuario;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/usuarios")
public class UserResource {

    @GetMapping
    public ResponseEntity<Usuario> buscarTodos(){
        Usuario u = new Usuario(1, "joao", "joao@gmail.com", "99999999", "123");
        return ResponseEntity.ok().body(u);
    }
}
