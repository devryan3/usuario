package com.devryan34.usuario.business;

import com.devryan34.usuario.business.converter.UsuarioConverter;
import com.devryan34.usuario.business.dto.UsuarioDTO;
import com.devryan34.usuario.infrastructure.entitys.Usuario;
import com.devryan34.usuario.infrastructure.exceptions.ConflictEception;
import com.devryan34.usuario.infrastructure.exceptions.ResourceNotFoundException;
import com.devryan34.usuario.infrastructure.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class usuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioConverter usuarioConverter;
    private final PasswordEncoder passwordEncoder;

    public UsuarioDTO salvarUsuario(UsuarioDTO usuarioDTO) {
        emailExite(usuarioDTO.getEmail());
        usuarioDTO.setSenha(passwordEncoder.encode(usuarioDTO.getSenha()));
        Usuario usuario = usuarioConverter.parausuario(usuarioDTO);
        return usuarioConverter.parausuarioDTO(usuarioRepository.save(usuario));
    }

    public void emailExite(String email) {
        try {
            boolean exite = verificarEmailExistente(email);
            if (exite) {
                throw new RuntimeException("Email já cadastrado" + email);
            }
        }catch (ConflictEception e){
            throw new ConflictEception  ("Email já cadastrado" + e.getCause());
        }
    }

    public boolean verificarEmailExistente(String email) {
        return usuarioRepository.existsByEmail(email);
    }

    public Usuario buscarUsuarioPorEmail(String email) {
        return (Usuario) usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Email não encontrado: " + email));
    }

    public void deletaUsuarioPorEmail(String email) { usuarioRepository.deleteByEmail(email);
        
    }
}
