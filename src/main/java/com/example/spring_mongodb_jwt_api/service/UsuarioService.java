package com.example.spring_mongodb_jwt_api.service;

import com.example.spring_mongodb_jwt_api.dto.request.UsuarioRequest;
import com.example.spring_mongodb_jwt_api.dto.response.UsuarioResponse;

import java.util.List;

public interface UsuarioService {

    List<UsuarioResponse> listar();

    UsuarioResponse buscarPorId(String id);

    UsuarioResponse guardar(UsuarioRequest request);

    UsuarioResponse actualizar(String id, UsuarioRequest request);

    void eliminar(String id);

}