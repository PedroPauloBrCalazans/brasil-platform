package br.com.platform.identity.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

@Entity
@Table(name = "usuario_papel", schema = "app")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class UsuarioPapel {

    @EmbeddedId
    private UsuarioPapelId id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("usuarioId")
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("papelCodigo")
    @JoinColumn(name = "papel_codigo", nullable = false)
    private Papel papel;

    @Column(name = "atribuido_em", nullable = false,
            insertable = false, updatable = false)
    private OffsetDateTime atribuidoEm;

    public UsuarioPapel(Usuario usuario, Papel papel) {
        this.usuario = usuario;
        this.papel = papel;
        this.id = new UsuarioPapelId(
                usuario.getId(),
                papel.getCodigo()
        );
    }
}
