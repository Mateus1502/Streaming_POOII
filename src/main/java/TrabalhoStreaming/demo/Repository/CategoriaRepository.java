package TrabalhoStreaming.demo.Repository;
import TrabalhoStreaming.demo.Entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria,Integer> {

    List<Categoria> findAllByOrderNomeAsc(String nome);
}
