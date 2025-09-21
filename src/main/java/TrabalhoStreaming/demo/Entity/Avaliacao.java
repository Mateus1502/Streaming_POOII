package TrabalhoStreaming.demo.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Avaliacao")
public class Avaliacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false)
    private Integer video_id;
    @Column(nullable = false)
    private Integer nota;
    private String comentario;
    //MUITAS avaliações para UM perfil
    @ManyToOne
    @JoinColumn(name = "perfil_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_avaliacao_perfil"))
    private Perfil perfil;
    /*MUITAS avaliações para UM vídeo
    @ManyToOne
    @JoinColumn(name = "video_id")
    private Video video;*/

    public Avaliacao(){}

    public Avaliacao(Integer id, Perfil perfil, Integer video_id, Integer nota, String comentario){
        this.id= id;
        this.perfil = perfil;
        this.video_id = video_id;
        this.nota = nota;
    }

    public Integer getId() {
        return id;
    }


    public Integer getVideo_id() {
        return video_id;
    }

    public Integer getNota() {
        return nota;
    }

    public String getComentario() {
        return comentario;
    }

    public void setId(Integer id) {
        this.id = id;
    }


    public void setVideo_id(Integer video_id) {
        this.video_id = video_id;
    }

    public void setNota(Integer nota) {
        this.nota = nota;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }
}
