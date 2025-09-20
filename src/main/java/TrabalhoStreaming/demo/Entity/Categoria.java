package TrabalhoStreaming.demo.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "categoria")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false, unique = true, length = 255)
    private String nome;

    /*@OneToMany AQUI VAMOS CONECTAR COM A TABELA DE VÍDEO
    @JoinColumn(name = "video_id")
    private List<Video> videos;*/
    public Categoria(){}
    public Categoria(Integer id,String nome){
        this.id = id;
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id= id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
