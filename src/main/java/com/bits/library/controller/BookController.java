package com.bits.library.controller;

import com.bits.library.entity.Book;
import com.bits.library.service.AuthorService;
import com.bits.library.service.BookService;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final AuthorService authorService;

    public BookController(BookService bookService, AuthorService authorService) {
        this.bookService = bookService;
        this.authorService = authorService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("books", bookService.findAllWithAuthor());
        return "books/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("authors", authorService.findAll());
        return "books/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("book") Book book,
                         BindingResult bindingResult,
                         @RequestParam("authorId") Long authorId,
                         RedirectAttributes redirectAttributes,
                         Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("authors", authorService.findAll());
            model.addAttribute("selectedAuthorId", authorId);
            return "books/form";
        }
        try {
            bookService.create(book, authorId);
        } catch (DataIntegrityViolationException ex) {
            model.addAttribute("authors", authorService.findAll());
            model.addAttribute("selectedAuthorId", authorId);
            model.addAttribute("errorMessage", ex.getMessage());
            return "books/form";
        }
        redirectAttributes.addFlashAttribute("successMessage", "Book created successfully.");
        return "redirect:/books";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Book book = bookService.findById(id);
        model.addAttribute("book", book);
        model.addAttribute("authors", authorService.findAll());
        model.addAttribute("selectedAuthorId", book.getAuthor().getId());
        return "books/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("book") Book book,
                         BindingResult bindingResult,
                         @RequestParam("authorId") Long authorId,
                         RedirectAttributes redirectAttributes,
                         Model model) {
        if (bindingResult.hasErrors()) {
            book.setId(id);
            model.addAttribute("authors", authorService.findAll());
            model.addAttribute("selectedAuthorId", authorId);
            return "books/form";
        }
        try {
            bookService.update(id, book, authorId);
        } catch (DataIntegrityViolationException ex) {
            book.setId(id);
            model.addAttribute("authors", authorService.findAll());
            model.addAttribute("selectedAuthorId", authorId);
            model.addAttribute("errorMessage", ex.getMessage());
            return "books/form";
        }
        redirectAttributes.addFlashAttribute("successMessage", "Book updated successfully.");
        return "redirect:/books";
    }
}
