package br.com.platform.identity.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Embeddable
@Getter
@EqualsAndHashCode
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class UsuarioPapelId implements Serializable {

    private static final long serialVersionUID = 1L;

    @Column(name = "usuario_id")
    private Long usuarioId;

    @Column(name = "papel_codigo", length = 30)
    private String papelCodigo;

    public UsuarioPapelId(Long usuarioId, String papelCodigo) {
        this.usuarioId = usuarioId;
        this.papelCodigo = papelCodigo;
    }
}