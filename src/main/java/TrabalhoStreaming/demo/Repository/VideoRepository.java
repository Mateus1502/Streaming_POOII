package TrabalhoStreaming.demo.Repository;
import TrabalhoStreaming.demo.Entity.Categoria;
import TrabalhoStreaming.demo.Entity.Video;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VideoRepository extends JpaRepository<Video, Long> {
    List<Video> findByTituloContainingIgnoreCase(String titulo);
    List<Video> findByCategoriaId(int categoriaId);
    List<Video> findTop10ByOrderByVisualizacoesDesc();
    List<Video> findByTituloContainingIgnoreCaseOrderByTituloAsc(String titulo);
    List<Video> findByCategoriaIdOrderByTituloAsc(Integer categoriaId);
}

