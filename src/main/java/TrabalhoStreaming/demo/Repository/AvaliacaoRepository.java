package TrabalhoStreaming.demo.Repository;
import TrabalhoStreaming.demo.Entity.Avaliacao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AvaliacaoRepository extends JpaRepository<Avaliacao,Integer> {
    // Lista as 10 melhores notas
    List<Avaliacao> findTop10ByOrderByNotaDesc();
}
