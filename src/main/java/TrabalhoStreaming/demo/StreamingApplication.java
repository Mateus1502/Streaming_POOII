package TrabalhoStreaming.demo;

import TrabalhoStreaming.demo.Entity.Avaliacao;
import TrabalhoStreaming.demo.Entity.Categoria;
import TrabalhoStreaming.demo.Entity.Perfil;
import TrabalhoStreaming.demo.Entity.Usuario;
import TrabalhoStreaming.demo.Entity.Video;
import TrabalhoStreaming.demo.Entity.Visualizacao;
import TrabalhoStreaming.demo.Repository.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@SpringBootApplication
public class StreamingApplication {

    public static void main(String[] args) {
        SpringApplication.run(StreamingApplication.class, args);
    }

    @Bean
    @Transactional
    public CommandLineRunner runApp(
            AvaliacaoRepository avaliacaoRepository,
            CategoriaRepository categoriaRepository,
            VideoRepository videoRepository,
            PerfilRepository perfilRepository,
            UsuarioRepository usuarioRepository,
            VisualizacaoRepository visualizacaoRepository
    ) {
        return args -> {
            // Lógica para popular o banco de dados (SEEDER)
            System.out.println("Populando o banco de dados com dados de teste...");
            visualizacaoRepository.deleteAll();
            avaliacaoRepository.deleteAll();
            videoRepository.deleteAll();
            categoriaRepository.deleteAll();
            perfilRepository.deleteAll();
            usuarioRepository.deleteAll();

            Categoria acao = new Categoria("Ação");
            Categoria comedia = new Categoria("Comédia");
            Categoria drama = new Categoria("Drama");
            categoriaRepository.saveAll(List.of(acao, comedia, drama));

            Video video1 = new Video("Missão Impossível", "Filme de ação com muitas explosões.", 120, acao);
            Video video2 = new Video("Uma Missão de Risco", "Um herói improvável enfrenta um perigo eminente.", 95, acao);
            Video video3 = new Video("Comédia da Vida", "Uma comédia sobre as pequenas coisas da vida.", 88, comedia);
            Video video4 = new Video("Drama Familiar", "Um drama emocionante sobre uma família.", 110, drama);
            videoRepository.saveAll(List.of(video1, video2, video3, video4));

            Usuario usuario1 = new Usuario("Maria", "maria@email.com", "senha123");
            usuarioRepository.save(usuario1);
            Perfil perfil1 = new Perfil("Mariazinha", usuario1);
            perfilRepository.save(perfil1);

            visualizacaoRepository.save(new Visualizacao(video1, perfil1, LocalDateTime.now(), 50));
            visualizacaoRepository.save(new Visualizacao(video1, perfil1, LocalDateTime.now(), 100));
            visualizacaoRepository.save(new Visualizacao(video2, perfil1, LocalDateTime.now(), 20));
            visualizacaoRepository.save(new Visualizacao(video3, perfil1, LocalDateTime.now(), 30));
            visualizacaoRepository.save(new Visualizacao(video4, perfil1, LocalDateTime.now(), 90));

            avaliacaoRepository.save(new Avaliacao(video1, perfil1, 5, "Muito bom!"));
            avaliacaoRepository.save(new Avaliacao(video2, perfil1, 4, "Interessante."));
            avaliacaoRepository.save(new Avaliacao(video3, perfil1, 3, "Razoável."));
            avaliacaoRepository.save(new Avaliacao(video4, perfil1, 5, "Melhor drama de todos!"));
            System.out.println("Dados de teste populados com sucesso.\n");

            // Top 10 Vídeos Mais Bem Avaliados
            System.out.println("--- Top 10 Vídeos Mais Bem Avaliados ---");
            List<Avaliacao> topAvaliacoes = avaliacaoRepository.findTop10ByOrderByNotaDesc();
            if (topAvaliacoes.isEmpty()) {
                System.out.println("Não há avaliações suficientes para a lista.");
            } else {
                topAvaliacoes.forEach(avaliacao ->
                        System.out.println("Vídeo: " + avaliacao.getVideo().getTitulo()
                                + " | Nota: " + avaliacao.getNota()
                                + " | Comentário: " + avaliacao.getComentario()));
            }
            System.out.println();

            // Vídeos por categoria
            System.out.println("Listando todos os vídeos por categoria em ordem alfabética:");
            List<Categoria> categorias = categoriaRepository.findAllByOrderByNomeAsc();
            for (Categoria categoria : categorias) {
                System.out.println("--- Categoria: " + categoria.getNome() + " ---");
                List<Video> videos = videoRepository.findByCategoriaIdOrderByTituloAsc(categoria.getId());
                if (videos.isEmpty()) {
                    System.out.println("Nenhum vídeo nesta categoria.");
                } else {
                    videos.forEach(video -> System.out.println("-> " + video.getTitulo()));
                }
                System.out.println();
            }

            // Top 10 Vídeos Mais Assistidos
            System.out.println("--- Top 10 Vídeos Mais Assistidos ---");
            List<Visualizacao> todasVisualizacoes = visualizacaoRepository.findAll();
            Map<Video, Long> contagemPorVideo = todasVisualizacoes.stream()
                    .collect(Collectors.groupingBy(Visualizacao::getVideo, Collectors.counting()));

            List<Map.Entry<Video, Long>> top10Videos = contagemPorVideo.entrySet().stream()
                    .sorted(Map.Entry.<Video, Long>comparingByValue().reversed())
                    .limit(10)
                    .collect(Collectors.toList());

            if (top10Videos.isEmpty()) {
                System.out.println("Não há vídeos suficientes.");
            } else {
                for (int i = 0; i < top10Videos.size(); i++) {
                    Map.Entry<Video, Long> entry = top10Videos.get(i);
                    System.out.println((i + 1) + ". " + entry.getKey().getTitulo()
                            + " | Visualizações: " + entry.getValue());
                }
            }
            System.out.println();

            // Busca por título
            System.out.println("--- Buscando filmes pelo título ---");
            List<Video> encontrados = videoRepository.findByTituloContainingIgnoreCaseOrderByTituloAsc("Missão");
            if (encontrados.isEmpty()) {
                System.out.println("Nenhum filme encontrado com 'Missão'.");
            } else {
                encontrados.forEach(video -> System.out.println("-> " + video.getTitulo()
                        + " | Categoria: " + video.getCategoria().getNome()));
            }
            System.out.println();

            // Usuário que mais assistiu
            System.out.println("--- O Usuário que Mais Assistiu Vídeos ---");
            Map<Perfil, Long> contagemPorPerfil = todasVisualizacoes.stream()
                    .collect(Collectors.groupingBy(Visualizacao::getPerfil, Collectors.counting()));

            Optional<Map.Entry<Perfil, Long>> perfilMaisAssistente = contagemPorPerfil.entrySet().stream()
                    .max(Map.Entry.comparingByValue());

            perfilMaisAssistente.ifPresent(entry ->
                    System.out.println("Perfil: " + entry.getKey().getNomePerfil()
                            + " | Usuário: " + entry.getKey().getUsuario().getNome()
                            + " | Total de Visualizações: " + entry.getValue()));
        };
    }
}
