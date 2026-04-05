package com.joaobarbosa.primeiroCRUD.business;

import com.joaobarbosa.primeiroCRUD.infrastructure.entity.Usuario;
import com.joaobarbosa.primeiroCRUD.infrastructure.exceptions.ConflictException;
import com.joaobarbosa.primeiroCRUD.infrastructure.exceptions.ResourceNotFoundException;
import com.joaobarbosa.primeiroCRUD.infrastructure.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    // método para salva o usuário
    public Usuario salvarUsuario(Usuario usuario) {
        try {
            validadorDeEmailExistente(usuario.getEmail());
            usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
            return usuarioRepository.save(usuario);

        } catch (ConflictException e) {
            throw new ConflictException("Email já cadastrado", e.getCause());
        }
    }

    // método para validar se o email é ou não existente e retornar o conflict
    public void validadorDeEmailExistente(String email) {
        try {
            boolean exist = usuarioRepository.existsByEmail(email);
            if (exist) {
                throw new ConflictException("Email já cadastrado" + email);
            }
        } catch (ConflictException e) {
            throw new ConflictException("Email já cadastrado" + e.getCause());
        }
    }

    // método para validar se o email foi ou não cadastrado dentro do BD
    public boolean validadorDeEmailCadastrado(String email) {
        return usuarioRepository.existsByEmail(email);
    }

    public Usuario buscarUsuarioPorEmail(String email) {
        return usuarioRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("Email não encontrado" + email));
    }

    public void deletarUsuarioPorEmail(String email) {
    usuarioRepository.deleteByEmail(email);
    }
}
