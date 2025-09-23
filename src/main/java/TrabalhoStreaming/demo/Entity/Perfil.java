package TrabalhoStreaming.demo.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "perfil", uniqueConstraints = {
        @UniqueConstraint(name = "uk_perfil_nome", columnNames = "nome_perfil")
})
public class Perfil {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nome_perfil", nullable = false, length = 255, unique = true)
    private String nomePerfil;

    @ManyToOne(optional = false)
    @JoinColumn(name = "usuario_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_perfil_usuario"))
    private Usuario usuario;

    // Construtor vazio (necessário para o Hibernate)
    public Perfil() {}

    // Construtor com todos os atributos
    public Perfil(String nomePerfil, Usuario usuario) {
        this.nomePerfil = nomePerfil;
        this.usuario = usuario;
    }

    // Getters e Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNomePerfil() {
        return nomePerfil;
    }

    public void setNomePerfil(String nomePerfil) {
        this.nomePerfil = nomePerfil;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}