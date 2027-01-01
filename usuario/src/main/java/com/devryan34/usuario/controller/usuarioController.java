
package com.devryan34.usuario.controller;

import com.devryan34.usuario.business.dto.UsuarioDTO;
import com.devryan34.usuario.business.usuarioService;
import com.devryan34.usuario.infrastructure.entitys.Usuario;
import com.devryan34.usuario.infrastructure.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
public class usuarioController {

    private final usuarioService usuarioService;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    @PostMapping
    public ResponseEntity<UsuarioDTO> salvarUsuario(
            @RequestBody UsuarioDTO usuarioDTO) {

        return ResponseEntity.ok(
                usuarioService.salvarUsuario(usuarioDTO)
        );
    }

    @PostMapping("/login")
    public String login(@RequestBody UsuarioDTO usuarioDTO) {

        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                usuarioDTO.getEmail(),
                                usuarioDTO.getSenha()
                        )
                );

        return "Bearer " + jwtUtil.generateToken(
                authentication.getName()
        );
    }

    @GetMapping
    public ResponseEntity<List<Usuario>> buscaUsuarioPorEmail(
            @RequestParam("email") String email) {

        return ResponseEntity.ok(
                Collections.singletonList(
                        usuarioService.buscarUsuarioPorEmail(email)
                )
        );
    }

    @DeleteMapping("/{email}")
    public ResponseEntity<Void> deletaUsuarioPorEmail(
            @PathVariable String email) {

        usuarioService.deletaUsuarioPorEmail(email);

        return ResponseEntity.ok().build();
    }
}
