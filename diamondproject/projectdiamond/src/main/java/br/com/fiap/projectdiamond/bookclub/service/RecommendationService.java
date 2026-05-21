package br.com.fiap.projectdiamond.bookclub.service;

import br.com.fiap.projectdiamond.bookclub.dto.BookRecommendation;
import br.com.fiap.projectdiamond.bookclub.model.RecommendationLog;
import br.com.fiap.projectdiamond.bookclub.repository.RecommendationLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class RecommendationService {

    private final ChatClient.Builder chatClientBuilder;
    private final RecommendationLogRepository recommendationLogRepository;
    private final Random random = new Random();

    @Transactional
    public RecommendationLog generateAndSaveRecommendation(String genre, String mood) {
        ChatClient chatClient = chatClientBuilder.build();
        
        try {
            BookRecommendation recommendation = chatClient.prompt()
                    .user("""
                            Sugira uma leitura para o Clube do Livro.
                            Preferências:
                            - gênero: %s
                            - clima/intenção: %s

                            Retorne exatamente:
                            - book: "Título — Autor"
                            - reason: 1 parágrafo curto
                            - intensity: 0..100 (complexidade)
                            - talkingPoints: 4..7 tópicos
                            """.formatted(genre, mood))
                    .call()
                    .entity(BookRecommendation.class);

            RecommendationLog log = new RecommendationLog();
            log.setRequestedGenre(genre);
            log.setRecommendedBook(recommendation.book());
            log.setReason(recommendation.reason() + " | Pontos: " + String.join("; ", recommendation.talkingPoints()));
            log.setIntensity(recommendation.intensity());

            return recommendationLogRepository.save(log);
        } catch (Exception e) {
            // Fallback em caso de erro na IA
            RecommendationLog log = new RecommendationLog();
            log.setRequestedGenre(genre);
            log.setRecommendedBook("Recomendação (Modo Offline) - " + genre);
            log.setReason("Recomendação baseada em " + mood + ". Consulte a IA para detalhes completos.");
            log.setIntensity(random.nextInt(100));
            return recommendationLogRepository.save(log);
        }
    }

    @Transactional(readOnly = true)
    public List<RecommendationLog> getAllRecommendationLogs() {
        return recommendationLogRepository.findAll();
    }

    @Transactional(readOnly = true)
    public RecommendationLog getRecommendationLogById(Long id) {
        return recommendationLogRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Recomendação não encontrada com id: " + id));
    }

    @Transactional
    public void deleteRecommendationLog(Long id) {
        if (!recommendationLogRepository.existsById(id)) {
            throw new RuntimeException("Recomendação não encontrada com id: " + id);
        }
        recommendationLogRepository.deleteById(id);
    }
}