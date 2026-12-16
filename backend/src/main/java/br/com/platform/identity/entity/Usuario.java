package br.com.platform.identity.entity;

import jakarta.persistence.*;
import lombok.Getter;

import java.time.OffsetDateTime;
import java.util.Locale;

@Entity
@Table(name = "usuario", schema = "app")
@Getter
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "email", nullable = false, length = 254)
    private String email;

    @Column(name = "senha_hash", nullable = false, length = 255)
    private String senhaHash;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 30)
    private UsuarioStatus status;

    @Column(name = "email_verificado_em")
    private OffsetDateTime emailVerificadoEm;

    @Column(name = "criado_em", nullable = false, updatable = false)
    private OffsetDateTime criadoEm;

    @Column(name = "atualizado_em", nullable = false)
    private OffsetDateTime atualizadoEm;

    protected Usuario() {
        // Construtor exigido pelo JPA
    }

    public Usuario(String email, String senhaHash) {
        this.email = normalizarEmail(email);
        this.senhaHash = senhaHash;
        this.status = UsuarioStatus.PENDENTE;
    }

    public void atualizarEmail(String email) {
        this.email = normalizarEmail(email);
        this.emailVerificadoEm = null;
    }

    public void atualizarSenhaHash(String senhaHash) {
        this.senhaHash = senhaHash;
    }

    public void atualizarStatus(UsuarioStatus status) {
        this.status = status;
    }

    public void verificarEmail() {
        this.emailVerificadoEm = OffsetDateTime.now();
    }

    @PrePersist
    protected void prePersist() {
        OffsetDateTime agora = OffsetDateTime.now();

        this.criadoEm = agora;
        this.atualizadoEm = agora;
    }

    @PreUpdate
    protected void preUpdate() {
        this.atualizadoEm = OffsetDateTime.now();
    }

    private String normalizarEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("O e-mail é obrigatório.");
        }

        return email.trim().toLowerCase(Locale.ROOT);
    }
}
