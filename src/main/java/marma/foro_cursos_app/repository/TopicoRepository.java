package marma.foro_cursos_app.repository;

import marma.foro_cursos_app.model.Topico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface TopicoRepository extends JpaRepository<Topico, Integer> {

}
