package com.gustavo.backend.modules.identity.usuario.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UsuarioRequestDto {

    @NotBlank(message = "El nombre de usuario es requerido")
    @Size(min = 4, max = 50, message = "El nombre de usuario debe tener entre 4 y 50 caracteres")
    private String username;

    @NotBlank(message = "El correo electronico es requerido")
    @Email(message = "Debe proporcionar un correo electronico valido")
    private String email;

    @NotBlank(message = "La contrasena es requerida")
    @Size(min = 6, message = "La contrasena debe tener al menos 6 caracteres")
    private String password;

    private Integer empleadoId;

    private Boolean requiereCambioPass;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Integer getEmpleadoId() {
        return empleadoId;
    }

    public void setEmpleadoId(Integer empleadoId) {
        this.empleadoId = empleadoId;
    }

    public Boolean getRequiereCambioPass() {
        return requiereCambioPass;
    }

    public void setRequiereCambioPass(Boolean requiereCambioPass) {
        this.requiereCambioPass = requiereCambioPass;
    }
}
