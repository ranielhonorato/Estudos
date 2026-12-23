package com.pedidos.pedidos.config;

import com.pedidos.pedidos.entities.Usuario;
import com.pedidos.pedidos.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.Arrays;

@Configuration
@Profile("teste")
public class TesteConfig implements CommandLineRunner {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public void run(String... args) throws Exception {
        Usuario u1 = new Usuario(null, "Maria Brown", "maria@gmail.com", "999999","123");
        Usuario u2 = new Usuario(null, "Joao Black", "joao@gmail.com", "9999999","123");

        usuarioRepository.saveAll(Arrays.asList(u1,u2));
    }
}