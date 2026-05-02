package com.bits.library.repository;

import com.bits.library.dto.BookAuthorView;
import com.bits.library.entity.Author;
import com.bits.library.entity.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.TestPropertySource;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase
@TestPropertySource(properties = {
        "spring.sql.init.mode=never",
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;
    @Autowired
    private AuthorRepository authorRepository;

    @Test
    void findByIsbn_returnsBookWhenPresent() {
        Author author = authorRepository.save(new Author("Test Author", "test@a.com", "IN"));
        bookRepository.save(new Book("Test Book", "ISBN-001", 100.0, 2020, author));

        Optional<Book> found = bookRepository.findByIsbn("ISBN-001");

        assertThat(found).isPresent();
        assertThat(found.get().getTitle()).isEqualTo("Test Book");
    }

    @Test
    void findAllWithAuthor_performsInnerJoinAndReturnsView() {
        Author a1 = authorRepository.save(new Author("Alice", "alice@a.com", "IN"));
        Author a2 = authorRepository.save(new Author("Bob", "bob@a.com", "US"));
        bookRepository.save(new Book("Book A", "I-100", 200.0, 2021, a1));
        bookRepository.save(new Book("Book B", "I-200", 300.0, 2022, a2));

        List<BookAuthorView> views = bookRepository.findAllWithAuthor();

        assertThat(views).hasSize(2);
        assertThat(views).extracting(BookAuthorView::getAuthorName)
                .containsExactlyInAnyOrder("Alice", "Bob");
        assertThat(views).extracting(BookAuthorView::getTitle)
                .containsExactlyInAnyOrder("Book A", "Book B");
    }
}
