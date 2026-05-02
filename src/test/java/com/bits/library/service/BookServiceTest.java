package com.bits.library.service;

import com.bits.library.entity.Author;
import com.bits.library.entity.Book;
import com.bits.library.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock private BookRepository bookRepository;
    @Mock private AuthorService authorService;

    @InjectMocks private BookService bookService;

    private Author author;

    @BeforeEach
    void setup() {
        author = new Author("A", "a@a.com", "IN");
        author.setId(1L);
    }

    @Test
    void create_setsAuthorAndPersists() {
        Book book = new Book("T", "ISBN1", 100.0, 2020, null);
        when(authorService.findById(1L)).thenReturn(author);
        when(bookRepository.save(any(Book.class))).thenAnswer(inv -> inv.getArgument(0));

        Book saved = bookService.create(book, 1L);

        assertThat(saved.getAuthor()).isEqualTo(author);
        verify(bookRepository).save(book);
    }

    @Test
    void create_translatesIntegrityViolation() {
        Book book = new Book("T", "DUP", 100.0, 2020, null);
        when(authorService.findById(1L)).thenReturn(author);
        when(bookRepository.save(any(Book.class)))
                .thenThrow(new DataIntegrityViolationException("constraint"));

        assertThatThrownBy(() -> bookService.create(book, 1L))
                .isInstanceOf(DataIntegrityViolationException.class)
                .hasMessageContaining("DUP");
    }

    @Test
    void update_appliesChangesAndReassignsAuthor() {
        Book existing = new Book("Old", "I", 50.0, 2000, author);
        existing.setId(5L);
        Book updates = new Book("New", "I2", 99.0, 2021, null);

        when(bookRepository.findById(5L)).thenReturn(Optional.of(existing));
        when(authorService.findById(1L)).thenReturn(author);
        when(bookRepository.save(any(Book.class))).thenAnswer(inv -> inv.getArgument(0));

        Book result = bookService.update(5L, updates, 1L);

        assertThat(result.getTitle()).isEqualTo("New");
        assertThat(result.getIsbn()).isEqualTo("I2");
        assertThat(result.getPrice()).isEqualTo(99.0);
        assertThat(result.getAuthor()).isEqualTo(author);
    }

    @Test
    void findById_throwsWhenMissing() {
        when(bookRepository.findById(99L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> bookService.findById(99L))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
