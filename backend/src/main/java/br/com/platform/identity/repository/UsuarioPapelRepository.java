package br.com.platform.identity.repository;

import br.com.platform.identity.entity.UsuarioPapel;
import br.com.platform.identity.entity.UsuarioPapelId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UsuarioPapelRepository extends JpaRepository<UsuarioPapel, UsuarioPapelId> {

    List<UsuarioPapel> findByUsuarioId(Long usuarioId);

    boolean existsByUsuarioIdAndPapelCodigo(
            Long usuarioId,
            String papelCodigo
    );
}
