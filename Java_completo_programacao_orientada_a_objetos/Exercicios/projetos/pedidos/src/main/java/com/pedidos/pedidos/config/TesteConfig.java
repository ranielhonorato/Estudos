package com.pedidos.pedidos.config;

import com.pedidos.pedidos.entities.*;
import com.pedidos.pedidos.entities.enums.StatusPedido;
import com.pedidos.pedidos.repositories.*;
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

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private PedidoItemRepository pedidoItemRepository;

    @Override
    public void run(String... args) throws Exception {

        Categoria cat1 = new Categoria(null, "Eletronicos");
        Categoria cat2 = new Categoria(null, "Livros");
        Categoria cat3 = new Categoria(null, "Computadores");

        Produto p1 = new Produto(null, "The Lord of the Rings", "Lorem ipsum dolor sit amet, consectetur.", 90.5, "");
        Produto p2 = new Produto(null, "Smart TV", "Nulla eu imperdiet purus. Maecenas ante.", 2190.0, "");
        Produto p3 = new Produto(null, "Macbook Pro", "Nam eleifend maximus tortor, at mollis.", 1250.0, "");
        Produto p4 = new Produto(null, "PC Gamer", "Donec aliquet odio ac rhoncus cursus.", 1200.0, "");
        Produto p5 = new Produto(null, "Rails for Dummies", "Cras fringilla convallis sem vel faucibus.", 100.99, "");

        categoriaRepository.saveAll(Arrays.asList(cat1, cat2, cat3));
        produtoRepository.saveAll(Arrays.asList(p1,p2,p3,p4,p5));

        p1.getCategorias().add(cat2);
        p2.getCategorias().add(cat1);
        p2.getCategorias().add(cat3);
        p3.getCategorias().add(cat3);
        p4.getCategorias().add(cat3);
        p5.getCategorias().add(cat2);

        produtoRepository.saveAll(Arrays.asList(p1,p2,p3,p4,p5));

        Usuario u1 = new Usuario(null, "Maria Brown", "maria@gmail.com", "999999","123");
        Usuario u2 = new Usuario(null, "Joao Black", "joao@gmail.com", "9999999","123");

        usuarioRepository.saveAll(Arrays.asList(u1,u2));

        Pedido pd1 = new Pedido(null, Instant.parse("2026-12-21T19:40:02Z"), StatusPedido.PAGO,u1);
        Pedido pd2 = new Pedido(null, Instant.parse("2026-12-22T20:56:22Z"), StatusPedido.AGUARDANDO_PAGAMENTO,u2);
        Pedido pd3 = new Pedido(null, Instant.parse("2026-12-23T21:58:12Z"), StatusPedido.AGUARDANDO_PAGAMENTO,u1);

        pedidoRepository.saveAll(Arrays.asList(pd1,pd2,pd3));

        PedidoItem pdi1 = new PedidoItem(pd1, p1,2, p1.getPreco());
        PedidoItem pdi2 = new PedidoItem(pd1, p3,1, p3.getPreco());
        PedidoItem pdi3 = new PedidoItem(pd2, p3,2, p3.getPreco());
        PedidoItem pdi4 = new PedidoItem(pd3, p5,2, p5.getPreco());

        pedidoItemRepository.saveAll(Arrays.asList(pdi1,pdi2,pdi3,pdi4));

        Pagamento pag1 = new Pagamento(null,Instant.parse("2026-12-21T22:40:02Z"),pd1);
        pd1.setPagamento(pag1);
        pedidoRepository.save(pd1);
    }
}