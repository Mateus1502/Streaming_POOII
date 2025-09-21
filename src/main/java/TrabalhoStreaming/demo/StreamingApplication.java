package TrabalhoStreaming.demo;

import TrabalhoStreaming.demo.Entity.Avaliacao;
import TrabalhoStreaming.demo.Entity.Categoria;
import TrabalhoStreaming.demo.Repository.AvaliacaoRepository;
import TrabalhoStreaming.demo.Repository.CategoriaRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class StreamingApplication {

    public static void main(String[] args) {
        SpringApplication.run(StreamingApplication.class, args);
    }

    @Bean
    CommandLineRunner top10(AvaliacaoRepository repo) {
        return args -> {
            System.out.println("Top 10 filmes: ");
            repo.findTop10ByOrderByNotaDesc().forEach(p ->
                    System.out.println("ID: " + p.getId() + " Nota: " + p.getNota()));
        };
    }
    @Bean
    CommandLineRunner todosNomes(CategoriaRepository repo) {
        return args -> {
            System.out.println("Top 10 filmes: ");
            repo.findAllByOrderByNomeAsc().forEach(p ->
                    System.out.println("ID: " + p.getId() + "Nome: "+p.getNome()));
        };
    }
}
