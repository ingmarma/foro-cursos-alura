package marma.foro_cursos_app.controller;

import marma.foro_cursos_app.model.Respuesta;
import marma.foro_cursos_app.model.Topico;
import marma.foro_cursos_app.model.Usuario;
import marma.foro_cursos_app.repository.RespuestaRepository;
import marma.foro_cursos_app.repository.TopicoRepository;
import marma.foro_cursos_app.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/respuestas")
public class RespuestaController {
    @Autowired
    private RespuestaRepository respuestaRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private TopicoRepository topicoRepository;

    @GetMapping
    public List<Respuesta> listar() {
        return respuestaRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<?> guardar(@RequestBody Respuesta respuesta) {
        // Validación básica
        if (respuesta.getAutor() == null || respuesta.getAutor().getId() == null ||
                respuesta.getTopico() == null || respuesta.getTopico().getId() == null) {
            return ResponseEntity.badRequest().body("La respuesta debe tener un autor y un tópico válidos.");
        }

        Optional<Usuario> autorOptional = usuarioRepository.findById(respuesta.getAutor().getId());
        Optional<Topico> topicoOptional = topicoRepository.findById(respuesta.getTopico().getId());

        if (autorOptional.isPresent() && topicoOptional.isPresent()) {
            respuesta.setAutor(autorOptional.get());
            respuesta.setTopico(topicoOptional.get());
            Respuesta nuevaRespuesta = respuestaRepository.save(respuesta);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevaRespuesta);
        } else {
            return ResponseEntity.badRequest().body("El ID del autor o del tópico no es válido.");
        }
    }
}
