package com.example.spring_mongodb_jwt_api.mapper;

import com.example.spring_mongodb_jwt_api.dto.request.RegisterRequest;
import com.example.spring_mongodb_jwt_api.dto.request.UsuarioRequest;
import com.example.spring_mongodb_jwt_api.dto.response.UsuarioResponse;
import com.example.spring_mongodb_jwt_api.entity.Usuario;
import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper {

    public Usuario toEntity(RegisterRequest request) {

        return Usuario.builder()
                .nombre(request.getNombre())
                .apellido(request.getApellido())
                .email(request.getEmail())
                .password(request.getPassword())
                .build();

    }

    public Usuario toEntity(UsuarioRequest request) {

        return Usuario.builder()
                .nombre(request.getNombre())
                .apellido(request.getApellido())
                .email(request.getEmail())
                .rol(request.getRol())
                .enabled(request.getEnabled())
                .build();

    }

    public UsuarioResponse toResponse(Usuario usuario) {

        return UsuarioResponse.builder()
                .id(usuario.getId())
                .nombre(usuario.getNombre())
                .apellido(usuario.getApellido())
                .email(usuario.getEmail())
                .rol(usuario.getRol())
                .enabled(usuario.getEnabled())
                .createdAt(usuario.getCreatedAt())
                .updatedAt(usuario.getUpdatedAt())
                .build();

    }

}