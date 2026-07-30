package com.example.spring_mongodb_jwt_api.service.impl;

import com.example.spring_mongodb_jwt_api.dto.request.UsuarioRequest;
import com.example.spring_mongodb_jwt_api.dto.response.UsuarioResponse;
import com.example.spring_mongodb_jwt_api.entity.Usuario;
import com.example.spring_mongodb_jwt_api.mapper.UsuarioMapper;
import com.example.spring_mongodb_jwt_api.repository.UsuarioRepository;
import com.example.spring_mongodb_jwt_api.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;

    @Override
    public List<UsuarioResponse> listar() {

        return usuarioRepository.findAll()
                .stream()
                .map(usuarioMapper::toResponse)
                .toList();

    }

    @Override
    public UsuarioResponse buscarPorId(String id) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        return usuarioMapper.toResponse(usuario);

    }

    @Override
    public UsuarioResponse guardar(UsuarioRequest request) {

        Usuario usuario = usuarioMapper.toEntity(request);

        return usuarioMapper.toResponse(
                usuarioRepository.save(usuario)
        );

    }

    @Override
    public UsuarioResponse actualizar(String id, UsuarioRequest request) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        usuario.setNombre(request.getNombre());
        usuario.setApellido(request.getApellido());
        usuario.setEmail(request.getEmail());

        if (request.getRol() != null) {
            usuario.setRol(request.getRol());
        }

        if (request.getEnabled() != null) {
            usuario.setEnabled(request.getEnabled());
        }

        return usuarioMapper.toResponse(
                usuarioRepository.save(usuario)
        );

    }

    @Override
    public void eliminar(String id) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        usuarioRepository.delete(usuario);

    }

}