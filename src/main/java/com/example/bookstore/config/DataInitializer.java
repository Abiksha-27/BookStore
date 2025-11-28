package com.example.bookstore.config;

import com.example.bookstore.model.Author;
import com.example.bookstore.model.Book;
import com.example.bookstore.model.Genre;
import com.example.bookstore.repository.AuthorRepository;
import com.example.bookstore.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    
    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;
    
    @Override
    public void run(String... args) throws Exception {
        // Create sample authors
        Author author1 = new Author(null, "George", "Orwell", "British", 
            LocalDate.of(1903, 6, 25), "george.orwell@example.com", null);
        
        Author author2 = new Author(null, "J.K.", "Rowling", "British", 
            LocalDate.of(1965, 7, 31), "jk.rowling@example.com", null);
        
        Author author3 = new Author(null, "Stephen", "King", "American", 
            LocalDate.of(1947, 9, 21), "stephen.king@example.com", null);
        
        authorRepository.saveAll(Arrays.asList(author1, author2, author3));
        
        // Create sample books
        Book book1 = new Book(null, "1984", "Dystopian social science fiction novel", 
            Genre.SCIENCE_FICTION, new BigDecimal("12.99"), 50, "978-0451524935", 
            null, "Secker & Warburg", author1, null, null);
        
        Book book2 = new Book(null, "Animal Farm", "Allegorical novella", 
            Genre.FICTION, new BigDecimal("10.99"), 30, "978-0451526342", 
            null, "Secker & Warburg", author1, null, null);
        
        Book book3 = new Book(null, "Harry Potter and the Philosopher's Stone", 
            "First book in the Harry Potter series", Genre.FANTASY, new BigDecimal("15.99"), 
            100, "978-0439708180", null, "Bloomsbury", author2, null, null);
        
        Book book4 = new Book(null, "The Shining", "Horror novel", 
            Genre.HORROR, new BigDecimal("13.99"), 25, "978-0307743657", 
            null, "Doubleday", author3, null, null);
        
        bookRepository.saveAll(Arrays.asList(book1, book2, book3, book4));
    }
}