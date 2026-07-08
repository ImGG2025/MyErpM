package com.gustavo.backend.modules.identity.auth.service;

import com.gustavo.backend.config.security.JwtService;
import com.gustavo.backend.modules.identity.auth.dto.LoginRequestDto;
import com.gustavo.backend.modules.identity.auth.dto.LoginResponseDto;
import com.gustavo.backend.modules.identity.roles.model.UsuarioRol;
import com.gustavo.backend.modules.identity.roles.repository.UsuarioRolRepository;
import com.gustavo.backend.modules.identity.usuario.model.Usuario;
import com.gustavo.backend.modules.identity.usuario.repository.UsuarioRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gustavo.backend.modules.identity.roles.service.RolService;
import java.util.List;
import java.util.ArrayList;
import java.util.Set;
import java.util.HashSet;
import java.util.stream.Collectors;

@Service
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final UsuarioRepository usuarioRepository;
    private final UsuarioRolRepository usuarioRolRepository;
    private final RolService rolService;
    private final JwtService jwtService;

    public AuthServiceImpl(AuthenticationManager authenticationManager,
                           UsuarioRepository usuarioRepository,
                           UsuarioRolRepository usuarioRolRepository,
                           RolService rolService,
                           JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.usuarioRepository = usuarioRepository;
        this.usuarioRolRepository = usuarioRolRepository;
        this.rolService = rolService;
        this.jwtService = jwtService;
    }

    @Override
    @Transactional(readOnly = true)
    public LoginResponseDto login(LoginRequestDto loginRequestDto) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequestDto.username(),
                        loginRequestDto.password()
                )
        );

        Usuario usuario = usuarioRepository.findByUsername(loginRequestDto.username())
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + loginRequestDto.username()));

        List<UsuarioRol> userRoles = usuarioRolRepository.findByUsuarioId(usuario.getId());
        List<String> roles = userRoles.stream()
                .map(ur -> "ROLE_" + ur.getRol().getNombre().toUpperCase())
                .collect(Collectors.toList());

        Set<String> authorities = new HashSet<>(rolService.obtenerPermisosEfectivos(usuario.getId(), null).permisos());
        authorities.addAll(roles);

        String token = jwtService.generarToken(usuario, new ArrayList<>(authorities));

        return new LoginResponseDto(
                token,
                "Bearer",
                usuario.getUsername(),
                usuario.getEmail(),
                roles
        );
    }
}
