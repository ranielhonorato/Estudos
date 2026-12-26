package com.pedidos.pedidos.service;

import com.pedidos.pedidos.entities.Usuario;
import com.pedidos.pedidos.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<Usuario> buscarTodos(){
        return usuarioRepository.findAll();
    }

    public Usuario buscarPorId(Long id){
         Optional<Usuario> obj = usuarioRepository.findById(id);
        return obj.get();
    }

    public Usuario salvarUsuario(Usuario usuario){
        return usuarioRepository.save(usuario);
    }

    public void deletarUsuarioPorId(Long id){
         usuarioRepository.deleteById(id);
    }

    public Usuario atualizarUsuario(Usuario usuario, Long id){
        Usuario entidade = usuarioRepository.getReferenceById(id);
        atualizarDados(entidade, usuario);
        return usuarioRepository.save(entidade);
    }

    private void atualizarDados(Usuario entidade, Usuario usuario) {
        entidade.setNome(usuario.getNome());
        entidade.setEmail(usuario.getEmail());
        entidade.setTelefone(usuario.getTelefone());
    }
}
