package TrabalhoStreaming.demo.Repository;

import TrabalhoStreaming.demo.Entity.Perfil;
import TrabalhoStreaming.demo.Entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

// PerfilRepository.java
public interface PerfilRepository extends JpaRepository<Perfil, Integer> {

    Optional<Perfil> findByNomePerfil(String nomePerfil);

    List<Perfil> findByUsuario(Usuario usuario);
}
