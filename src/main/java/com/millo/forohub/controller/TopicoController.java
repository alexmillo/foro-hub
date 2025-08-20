package com.millo.forohub.controller;

import com.millo.forohub.model.Topico;
import com.millo.forohub.model.Usuario;
import com.millo.forohub.repository.TopicoRepository;
import com.millo.forohub.repository.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    private final TopicoRepository topicoRepository;
    private final UsuarioRepository usuarioRepository;

    public TopicoController(TopicoRepository topicoRepository, UsuarioRepository usuarioRepository) {
        this.topicoRepository = topicoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping
    public List<Topico> listar() {
        return topicoRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Topico> detalle(@PathVariable Long id) {
        return topicoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody @Valid Topico topico, @RequestParam(required = false) Long autorId) {
        if (autorId != null) {
            Usuario autor = usuarioRepository.findById(autorId).orElse(null);
            if (autor == null) return ResponseEntity.badRequest().body("Autor no encontrado");
            topico.setAutor(autor);
        }
        Topico guardado = topicoRepository.save(topico);
        return ResponseEntity.ok(guardado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody @Valid Topico update) {
        return topicoRepository.findById(id).map(t -> {
            t.setTitulo(update.getTitulo());
            t.setMensaje(update.getMensaje());
            return ResponseEntity.ok(topicoRepository.save(t));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        return topicoRepository.findById(id).map(t -> {
            topicoRepository.delete(t);
            return ResponseEntity.noContent().build();
        }).orElse(ResponseEntity.notFound().build());
    }
}
