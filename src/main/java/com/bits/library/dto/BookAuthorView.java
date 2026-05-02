package com.bits.library.dto;

public class BookAuthorView {
    private Long bookId;
    private String title;
    private String isbn;
    private Double price;
    private Integer publicationYear;
    private Long authorId;
    private String authorName;
    private String authorCountry;

    public BookAuthorView(Long bookId, String title, String isbn, Double price,
                          Integer publicationYear, Long authorId, String authorName,
                          String authorCountry) {
        this.bookId = bookId;
        this.title = title;
        this.isbn = isbn;
        this.price = price;
        this.publicationYear = publicationYear;
        this.authorId = authorId;
        this.authorName = authorName;
        this.authorCountry = authorCountry;
    }

    public Long getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getIsbn() { return isbn; }
    public Double getPrice() { return price; }
    public Integer getPublicationYear() { return publicationYear; }
    public Long getAuthorId() { return authorId; }
    public String getAuthorName() { return authorName; }
    public String getAuthorCountry() { return authorCountry; }
}
