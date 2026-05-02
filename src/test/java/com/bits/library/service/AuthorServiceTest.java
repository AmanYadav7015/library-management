package com.bits.library.service;

import com.bits.library.entity.Author;
import com.bits.library.repository.AuthorRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthorServiceTest {

    @Mock private AuthorRepository authorRepository;
    @InjectMocks private AuthorService authorService;

    @Test
    void findAll_delegatesToRepository() {
        Author a = new Author("X", "x@x.com", "IN");
        when(authorRepository.findAll()).thenReturn(List.of(a));
        assertThat(authorService.findAll()).hasSize(1);
    }

    @Test
    void save_translatesIntegrityViolation() {
        Author a = new Author("X", "dup@x.com", "IN");
        when(authorRepository.save(any(Author.class)))
                .thenThrow(new DataIntegrityViolationException("c"));
        assertThatThrownBy(() -> authorService.save(a))
                .isInstanceOf(DataIntegrityViolationException.class)
                .hasMessageContaining("dup@x.com");
    }

    @Test
    void update_modifiesExisting() {
        Author existing = new Author("Old", "old@x.com", "IN");
        existing.setId(1L);
        when(authorRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(authorRepository.save(any(Author.class))).thenAnswer(i -> i.getArgument(0));

        Author updates = new Author("New", "new@x.com", "US");
        Author result = authorService.update(1L, updates);

        assertThat(result.getName()).isEqualTo("New");
        assertThat(result.getEmail()).isEqualTo("new@x.com");
        assertThat(result.getCountry()).isEqualTo("US");
    }
}
