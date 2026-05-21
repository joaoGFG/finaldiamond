package br.com.fiap.projectdiamond.bookclub.service;

import br.com.fiap.projectdiamond.bookclub.model.Book;
import br.com.fiap.projectdiamond.bookclub.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;

    @Transactional(readOnly = true)
    public Page<Book> findAll(Pageable pageable) {
        return bookRepository.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public Book findById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Livro não encontrado com id: " + id));
    }

    @Transactional(readOnly = true)
    public List<Book> findByGenre(String genre) {
        return bookRepository.findByGenreIgnoreCase(genre);
    }

    @Transactional(readOnly = true)
    public List<Book> searchByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    @Transactional
    public Book create(String title, String author, String genre, String summary) {
        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setGenre(genre);
        book.setSummary(summary);
        
        return bookRepository.save(book);
    }

    @Transactional
    public Book update(Long id, String title, String author, String genre, String summary) {
        Book book = findById(id);
        
        book.setTitle(title);
        book.setAuthor(author);
        book.setGenre(genre);
        book.setSummary(summary);
        
        return bookRepository.save(book);
    }

    @Transactional
    public void delete(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new RuntimeException("Livro não encontrado com id: " + id);
        }
        bookRepository.deleteById(id);
    }
}
