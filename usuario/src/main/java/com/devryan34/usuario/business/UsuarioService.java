package com.devryan34.usuario.business;

import com.devryan34.usuario.business.converter.UsuarioConverter;
import com.devryan34.usuario.business.dto.UsuarioDTO;
import com.devryan34.usuario.infrastructure.entitys.Usuario;
import com.devryan34.usuario.infrastructure.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioConverter usuarioConverter;

    public UsuarioDTO salvarUsuario(UsuarioDTO usuarioDTO) {

        Usuario usuario = usuarioConverter.parausuario(usuarioDTO);
        return usuarioConverter.parausuarioDTO(usuarioRepository.save(usuario));
    }
}
