package com.transporte.seguridad.service;

import com.transporte.seguridad.dto.LoginRequestDto;
import com.transporte.seguridad.dto.LoginResponseDto;
import com.transporte.seguridad.dto.RegisterRequestDto;
import com.transporte.seguridad.model.Usuario;
import com.transporte.seguridad.repository.UsuarioRepository;
import com.transporte.seguridad.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public LoginResponseDto login(LoginRequestDto dto) {
        Usuario usuario = repository.findByUsername(dto.getUsername())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (!passwordEncoder.matches(dto.getPassword(), usuario.getPassword())) {
            throw new RuntimeException("Contraseña incorrecta");
        }

        String token = jwtUtil.generarToken(usuario.getUsername(), usuario.getRol());
        return new LoginResponseDto(token, usuario.getUsername(), usuario.getRol());
    }

    public String register(RegisterRequestDto dto) {
        if (repository.existsByUsername(dto.getUsername())) {
            throw new RuntimeException("El usuario ya existe");
        }

        Usuario usuario = new Usuario();
        usuario.setUsername(dto.getUsername());
        usuario.setPassword(passwordEncoder.encode(dto.getPassword()));
        usuario.setRol(dto.getRol() != null ? dto.getRol() : "USER");

        repository.save(usuario);
        return "Usuario registrado exitosamente";
    }

    public boolean validarToken(String token) {
        return jwtUtil.validarToken(token);
    }
}
