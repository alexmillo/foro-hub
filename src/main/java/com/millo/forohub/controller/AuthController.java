package com.millo.forohub.controller;

import com.millo.forohub.dto.AuthRequest;
import com.millo.forohub.dto.AuthResponse;
import com.millo.forohub.model.Usuario;
import com.millo.forohub.security.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.millo.forohub.dto.UsuarioRegistroDTO;
import com.millo.forohub.repository.UsuarioRepository;

@RestController
@RequestMapping
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(AuthenticationManager authenticationManager, JwtService jwtService,
                          UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/auth/login")
    public ResponseEntity<AuthResponse> login(@RequestBody @Validated AuthRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );
        var user = (Usuario) authentication.getPrincipal();
        String token = jwtService.generateToken(user.getUsername(), java.util.Map.of("uid", user.getId()));
        return ResponseEntity.ok(new AuthResponse(token));
    }

    @PostMapping("/usuarios/registro")
    public ResponseEntity<?> registrar(@RequestBody @Validated UsuarioRegistroDTO dto) {
        if (usuarioRepository.findByEmail(dto.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body("Email ya registrado");
        }
        var usuario = new Usuario(dto.getNombre(), dto.getEmail(), passwordEncoder.encode(dto.getPassword()));
        usuarioRepository.save(usuario);
        return ResponseEntity.ok().build();
    }
}
