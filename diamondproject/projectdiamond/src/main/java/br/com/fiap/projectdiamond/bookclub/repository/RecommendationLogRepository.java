package br.com.fiap.projectdiamond.bookclub.repository;

import br.com.fiap.projectdiamond.bookclub.model.RecommendationLog;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecommendationLogRepository extends JpaRepository<RecommendationLog, Long> {

    List<RecommendationLog> findByRequestedGenreIgnoreCase(String requestedGenre);

    List<RecommendationLog> findByRecommendedBookContainingIgnoreCase(String recommendedBook);
}
