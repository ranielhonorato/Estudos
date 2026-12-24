package com.pedidos.pedidos.config;

import com.pedidos.pedidos.entities.Categoria;
import com.pedidos.pedidos.entities.Pedido;
import com.pedidos.pedidos.entities.Usuario;
import com.pedidos.pedidos.entities.enums.StatusPedido;
import com.pedidos.pedidos.repositories.CategoriaRepository;
import com.pedidos.pedidos.repositories.PedidoRepository;
import com.pedidos.pedidos.repositories.UsuarioRepository;
import com.pedidos.pedidos.resources.PedidoResource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.time.Instant;
import java.util.Arrays;

@Configuration
@Profile("teste")
public class TesteConfig implements CommandLineRunner {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;


    @Override
    public void run(String... args) throws Exception {

        Categoria cat1 = new Categoria(null, "Eletronicos");
        Categoria cat2 = new Categoria(null, "Livros");
        Categoria cat3 = new Categoria(null, "Computadores");

        categoriaRepository.saveAll(Arrays.asList(cat1, cat2, cat3));

        Usuario u1 = new Usuario(null, "Maria Brown", "maria@gmail.com", "999999","123");
        Usuario u2 = new Usuario(null, "Joao Black", "joao@gmail.com", "9999999","123");

        usuarioRepository.saveAll(Arrays.asList(u1,u2));

        Pedido p1 = new Pedido(null, Instant.parse("2026-12-21T19:40:02Z"), StatusPedido.PAGO,u1);
        Pedido p2 = new Pedido(null, Instant.parse("2026-12-22T20:56:22Z"), StatusPedido.AGUARDANDO_PAGAMENTO,u2);
        Pedido p3 = new Pedido(null, Instant.parse("2026-12-23T21:58:12Z"), StatusPedido.AGUARDANDO_PAGAMENTO,u1);

        pedidoRepository.saveAll(Arrays.asList(p1,p2,p3));


    }
}