package TrabalhoStreaming.demo.Repository;

import TrabalhoStreaming.demo.Entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

// UsuarioRepository.java
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    Optional<Usuario> findByEmail(String email);

    List<Usuario> findByDataCadastroAfter(LocalDateTime data);

    List<Usuario> findByNomeContainingIgnoreCase(String nome);
}