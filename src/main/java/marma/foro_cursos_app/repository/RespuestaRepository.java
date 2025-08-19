package marma.foro_cursos_app.repository;

import marma.foro_cursos_app.model.Respuesta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface RespuestaRepository extends JpaRepository<Respuesta, Integer> {
}
