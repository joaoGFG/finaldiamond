package br.com.fiap.projectdiamond.bookclub.repository;

import br.com.fiap.projectdiamond.bookclub.model.Book;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {

    Optional<Book> findByTitleIgnoreCase(String title);

    boolean existsByTitleIgnoreCase(String title);

    List<Book> findByTitleContainingIgnoreCase(String title);

    List<Book> findByGenreIgnoreCase(String genre);
}
