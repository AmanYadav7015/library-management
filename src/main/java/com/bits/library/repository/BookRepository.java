package com.bits.library.repository;

import com.bits.library.dto.BookAuthorView;
import com.bits.library.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    Optional<Book> findByIsbn(String isbn);

    /**
     * Custom query performing an INNER JOIN between books and authors,
     * returning a flattened projection used by the listing screen.
     */
    @Query("""
            SELECT new com.bits.library.dto.BookAuthorView(
                b.id, b.title, b.isbn, b.price, b.publicationYear,
                a.id, a.name, a.country)
            FROM Book b INNER JOIN b.author a
            ORDER BY a.name ASC, b.title ASC
            """)
    List<BookAuthorView> findAllWithAuthor();
}
