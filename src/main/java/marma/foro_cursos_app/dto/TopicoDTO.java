package marma.foro_cursos_app.dto;

import marma.foro_cursos_app.model.Topico;
import java.time.LocalDateTime;
public record TopicoDTO(
      Integer id,
      String titulo,
      String mensaje,
      LocalDateTime fechaCreacion,
      String status
) {
    public TopicoDTO(Topico topico) {
        this(topico.getId(), topico.getTitulo(), topico.getMensaje(), topico.getFechaCreacion(), topico.getStatus());
    }
}
