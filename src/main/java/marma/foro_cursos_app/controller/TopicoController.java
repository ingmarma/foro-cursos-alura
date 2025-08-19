package marma.foro_cursos_app.controller;

import marma.foro_cursos_app.model.Topico;
import marma.foro_cursos_app.model.Usuario;
import marma.foro_cursos_app.repository.TopicoRepository;
import marma.foro_cursos_app.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import marma.foro_cursos_app.dto.TopicoDTO;
import marma.foro_cursos_app.dto.TopicoFormDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.List;
import java.util.Optional;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository topicoRepository;
    @Autowired
    private UsuarioRepository usuarioRepository;


    @GetMapping
    public Page<TopicoDTO> listar(@PageableDefault(size = 10, page = 0, sort = "fechaCreacion") Pageable paginacion) {
        return topicoRepository.findAll(paginacion)
                .map(TopicoDTO::new);
    }
    @PostMapping
    public ResponseEntity<?> guardar(@RequestBody @Valid TopicoFormDTO topicoForm) {
        Optional<Usuario> autorOptional = usuarioRepository.findById(topicoForm.autorId());

        if (autorOptional.isEmpty()) {
            return ResponseEntity.badRequest().body("El ID del autor no es válido.");
        }

        Topico nuevoTopico = new Topico(
                topicoForm.titulo(),
                topicoForm.mensaje(),
                "ACTIVO",
                autorOptional.get()
        );

        Topico topicoGuardado = topicoRepository.save(nuevoTopico);
        return ResponseEntity.status(HttpStatus.CREATED).body(topicoGuardado);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Topico> buscarPorId(@PathVariable Integer id) {
        Optional<Topico> topicoOptional = topicoRepository.findById(id);
        if (topicoOptional.isPresent()) {
            return ResponseEntity.ok(topicoOptional.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id, @RequestBody @Valid TopicoFormDTO topicoForm) {
        Optional<Topico> topicoOptional = topicoRepository.findById(id);

        if (topicoOptional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Topico topico = topicoOptional.get();
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String usuarioActualEmail = authentication.getName();

        if (!topico.getAutor().getEmail().equals(usuarioActualEmail)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("No tienes permisos para modificar este tópico.");
        }

        topico.setTitulo(topicoForm.titulo());
        topico.setMensaje(topicoForm.mensaje());

        Topico topicoActualizado = topicoRepository.save(topico);
        return ResponseEntity.ok(topicoActualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id) {
        if (!topicoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        Optional<Topico> topicoOptional = topicoRepository.findById(id);
        Topico topico = topicoOptional.get();
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String usuarioActualEmail = authentication.getName();

        if (!topico.getAutor().getEmail().equals(usuarioActualEmail)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("No tienes permisos para eliminar este tópico.");
        }

        topicoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
