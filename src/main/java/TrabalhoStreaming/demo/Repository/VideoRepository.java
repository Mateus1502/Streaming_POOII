package TrabalhoStreaming.demo.Repository;
import TrabalhoStreaming.demo.Entity.Video;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VideoRepository extends JpaRepository<Video, Long> {
    List<Video> findByTituloContainingIgnoreCase(String titulo);
    List<Video> findByCategoriaId(int categoriaId);
}
