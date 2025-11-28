package com.example.bookstore.dto;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class BookResponse {
    private Long id;
    private String title;
    private String description;
    private String genre;
    private BigDecimal price;
    private Integer stockQuantity;
    private String isbn;
    private LocalDateTime publishedDate;
    private String publisher;
    private String authorName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
