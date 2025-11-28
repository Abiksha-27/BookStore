package com.example.bookstore.repository;

import com.example.bookstore.model.Book;
import com.example.bookstore.model.Genre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    
    List<Book> findByTitleContainingIgnoreCase(String title);
    
    List<Book> findByGenre(Genre genre);
    
    List<Book> findByAuthorId(Long authorId);
    
    List<Book> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);
    
    Optional<Book> findByIsbn(String isbn);
    
    @Query("SELECT b FROM Book b WHERE b.stockQuantity > 0")
    List<Book> findAvailableBooks();
    
    @Query("SELECT b FROM Book b WHERE LOWER(b.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(b.description) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Book> searchBooks(@Param("keyword") String keyword);
    
    @Query("SELECT b FROM Book b ORDER BY b.createdAt DESC LIMIT :limit")
    List<Book> findRecentBooks(@Param("limit") int limit);
}