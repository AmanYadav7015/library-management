-- Sample authors (10 rows)
INSERT INTO authors (id, name, email, country) VALUES (1, 'J.K. Rowling', 'jk.rowling@example.com', 'United Kingdom');
INSERT INTO authors (id, name, email, country) VALUES (2, 'George R.R. Martin', 'grrm@example.com', 'United States');
INSERT INTO authors (id, name, email, country) VALUES (3, 'Agatha Christie', 'agatha@example.com', 'United Kingdom');
INSERT INTO authors (id, name, email, country) VALUES (4, 'Haruki Murakami', 'murakami@example.com', 'Japan');
INSERT INTO authors (id, name, email, country) VALUES (5, 'Chetan Bhagat', 'chetan@example.com', 'India');
INSERT INTO authors (id, name, email, country) VALUES (6, 'Dan Brown', 'dan.brown@example.com', 'United States');
INSERT INTO authors (id, name, email, country) VALUES (7, 'Arundhati Roy', 'arundhati@example.com', 'India');
INSERT INTO authors (id, name, email, country) VALUES (8, 'Paulo Coelho', 'coelho@example.com', 'Brazil');
INSERT INTO authors (id, name, email, country) VALUES (9, 'Stephen King', 'stephen.king@example.com', 'United States');
INSERT INTO authors (id, name, email, country) VALUES (10, 'Jane Austen', 'jane.austen@example.com', 'United Kingdom');

-- Sample books (10 rows)
INSERT INTO books (id, title, isbn, price, publication_year, author_id) VALUES (1, 'Harry Potter and the Sorcerer''s Stone', '9780747532699', 499.00, 1997, 1);
INSERT INTO books (id, title, isbn, price, publication_year, author_id) VALUES (2, 'A Game of Thrones', '9780553103540', 799.00, 1996, 2);
INSERT INTO books (id, title, isbn, price, publication_year, author_id) VALUES (3, 'Murder on the Orient Express', '9780062073495', 299.00, 1934, 3);
INSERT INTO books (id, title, isbn, price, publication_year, author_id) VALUES (4, 'Norwegian Wood', '9780375704024', 599.00, 1987, 4);
INSERT INTO books (id, title, isbn, price, publication_year, author_id) VALUES (5, 'Five Point Someone', '9788129104595', 195.00, 2004, 5);
INSERT INTO books (id, title, isbn, price, publication_year, author_id) VALUES (6, 'The Da Vinci Code', '9780307474278', 699.00, 2003, 6);
INSERT INTO books (id, title, isbn, price, publication_year, author_id) VALUES (7, 'The God of Small Things', '9780812979657', 450.00, 1997, 7);
INSERT INTO books (id, title, isbn, price, publication_year, author_id) VALUES (8, 'The Alchemist', '9780061122415', 350.00, 1988, 8);
INSERT INTO books (id, title, isbn, price, publication_year, author_id) VALUES (9, 'The Shining', '9780307743657', 549.00, 1977, 9);
INSERT INTO books (id, title, isbn, price, publication_year, author_id) VALUES (10, 'Pride and Prejudice', '9780141439518', 250.00, 1813, 10);

-- Advance identity counters past the seeded IDs so new inserts don't collide.
ALTER TABLE authors ALTER COLUMN id RESTART WITH 11;
ALTER TABLE books ALTER COLUMN id RESTART WITH 11;
