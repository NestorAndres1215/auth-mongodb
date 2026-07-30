package com.example.spring_mongodb_jwt_api.dto.response;

import com.example.spring_mongodb_jwt_api.entity.Rol;
import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Builder
public class UsuarioResponse {

    private String id;

    private String nombre;

    private String apellido;

    private String email;

    private Rol rol;

    private Boolean enabled;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}