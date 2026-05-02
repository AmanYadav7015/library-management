package com.bits.library.service;

import com.bits.library.dto.BookAuthorView;
import com.bits.library.entity.Author;
import com.bits.library.entity.Book;
import com.bits.library.repository.BookRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorService authorService;

    public BookService(BookRepository bookRepository, AuthorService authorService) {
        this.bookRepository = bookRepository;
        this.authorService = authorService;
    }

    @Transactional(readOnly = true)
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<BookAuthorView> findAllWithAuthor() {
        return bookRepository.findAllWithAuthor();
    }

    @Transactional(readOnly = true)
    public Book findById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Book not found: " + id));
    }

    public Book create(Book book, Long authorId) {
        Author author = authorService.findById(authorId);
        book.setAuthor(author);
        try {
            return bookRepository.save(book);
        } catch (DataIntegrityViolationException ex) {
            throw new DataIntegrityViolationException(
                    "A book with ISBN '" + book.getIsbn() + "' already exists.", ex);
        }
    }

    public Book update(Long id, Book updates, Long authorId) {
        Book existing = findById(id);
        existing.setTitle(updates.getTitle());
        existing.setIsbn(updates.getIsbn());
        existing.setPrice(updates.getPrice());
        existing.setPublicationYear(updates.getPublicationYear());
        existing.setAuthor(authorService.findById(authorId));
        try {
            return bookRepository.save(existing);
        } catch (DataIntegrityViolationException ex) {
            throw new DataIntegrityViolationException(
                    "A book with ISBN '" + updates.getIsbn() + "' already exists.", ex);
        }
    }
}
