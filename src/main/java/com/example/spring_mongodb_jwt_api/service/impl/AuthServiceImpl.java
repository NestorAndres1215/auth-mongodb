package com.example.spring_mongodb_jwt_api.service.impl;

import com.example.spring_mongodb_jwt_api.dto.request.LoginRequest;
import com.example.spring_mongodb_jwt_api.dto.request.RegisterRequest;
import com.example.spring_mongodb_jwt_api.dto.response.JwtResponse;
import com.example.spring_mongodb_jwt_api.dto.response.MessageResponse;
import com.example.spring_mongodb_jwt_api.entity.Rol;
import com.example.spring_mongodb_jwt_api.entity.Usuario;
import com.example.spring_mongodb_jwt_api.mapper.UsuarioMapper;
import com.example.spring_mongodb_jwt_api.repository.UsuarioRepository;
import com.example.spring_mongodb_jwt_api.security.JwtService;
import com.example.spring_mongodb_jwt_api.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final UsuarioMapper usuarioMapper;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Override
    public MessageResponse register(RegisterRequest request) {


        if(usuarioRepository.existsByEmail(request.getEmail())) {
            return MessageResponse.builder()
                    .message("El correo ya está registrado")
                    .build();
        }

        Usuario usuario = usuarioMapper.toEntity(request);
        usuario.setPassword(passwordEncoder.encode(request.getPassword()));
        usuario.setRol(Rol.ROLE_USER);
        usuario.setEnabled(true);
        usuarioRepository.save(usuario);

        return MessageResponse.builder()
                .message("Usuario registrado correctamente")
                .build();

    }


    @Override
    public JwtResponse login(LoginRequest request) {

        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));

        Usuario usuario = usuarioRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        String token = jwtService.generateToken(usuario.getEmail());
        return JwtResponse.builder()
                .token(token)
                .type("Bearer")
                .build();

    }

}