package com.example.bookstore.service;
import com.example.bookstore.dto.BookRequest;
import com.example.bookstore.dto.BookResponse;
import com.example.bookstore.exception.ResourceNotFoundException;
import com.example.bookstore.model.Author;
import com.example.bookstore.model.Book;
import com.example.bookstore.model.Genre;
import com.example.bookstore.repository.AuthorRepository;
import com.example.bookstore.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookService {
    
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    
    public List<BookResponse> getAllBooks() {
        return bookRepository.findAll()
                .stream()
                .map(this::mapToBookResponse)
                .collect(Collectors.toList());
    }
    
    public BookResponse getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
        return mapToBookResponse(book);
    }
    
    @Transactional
    public BookResponse createBook(BookRequest bookRequest) {
        Author author = authorRepository.findById(bookRequest.getAuthorId())
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + bookRequest.getAuthorId()));
        
        Book book = new Book();
        book.setTitle(bookRequest.getTitle());
        book.setDescription(bookRequest.getDescription());
        book.setGenre(Genre.valueOf(bookRequest.getGenre().toUpperCase()));
        book.setPrice(bookRequest.getPrice());
        book.setStockQuantity(bookRequest.getStockQuantity());
        book.setIsbn(bookRequest.getIsbn());
        book.setPublisher(bookRequest.getPublisher());
        book.setAuthor(author);
        
        Book savedBook = bookRepository.save(book);
        return mapToBookResponse(savedBook);
    }
    
    @Transactional
    public BookResponse updateBook(Long id, BookRequest bookRequest) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
        
        if (bookRequest.getAuthorId() != null) {
            Author author = authorRepository.findById(bookRequest.getAuthorId())
                    .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + bookRequest.getAuthorId()));
            book.setAuthor(author);
        }
        
        book.setTitle(bookRequest.getTitle());
        book.setDescription(bookRequest.getDescription());
        book.setGenre(Genre.valueOf(bookRequest.getGenre().toUpperCase()));
        book.setPrice(bookRequest.getPrice());
        book.setStockQuantity(bookRequest.getStockQuantity());
        book.setIsbn(bookRequest.getIsbn());
        book.setPublisher(bookRequest.getPublisher());
        
        Book updatedBook = bookRepository.save(book);
        return mapToBookResponse(updatedBook);
    }
    
    @Transactional
    public void deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new ResourceNotFoundException("Book not found with id: " + id);
        }
        bookRepository.deleteById(id);
    }
    
    public List<BookResponse> searchBooks(String keyword) {
        return bookRepository.searchBooks(keyword)
                .stream()
                .map(this::mapToBookResponse)
                .collect(Collectors.toList());
    }
    
    public List<BookResponse> getBooksByGenre(String genre) {
        return bookRepository.findByGenre(Genre.valueOf(genre.toUpperCase()))
                .stream()
                .map(this::mapToBookResponse)
                .collect(Collectors.toList());
    }
    
    public List<BookResponse> getAvailableBooks() {
        return bookRepository.findAvailableBooks()
                .stream()
                .map(this::mapToBookResponse)
                .collect(Collectors.toList());
    }
    
    @Transactional
    public BookResponse updateStock(Long id, Integer quantity) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
        
        if (book.getStockQuantity() + quantity < 0) {
            throw new IllegalArgumentException("Insufficient stock");
        }
        
        book.setStockQuantity(book.getStockQuantity() + quantity);
        Book updatedBook = bookRepository.save(book);
        return mapToBookResponse(updatedBook);
    }
    
    private BookResponse mapToBookResponse(Book book) {
        BookResponse response = new BookResponse();
        response.setId(book.getId());
        response.setTitle(book.getTitle());
        response.setDescription(book.getDescription());
        response.setGenre(book.getGenre().name());
        response.setPrice(book.getPrice());
        response.setStockQuantity(book.getStockQuantity());
        response.setIsbn(book.getIsbn());
        response.setPublishedDate(book.getPublishedDate());
        response.setPublisher(book.getPublisher());
        response.setAuthorName(book.getAuthor().getFullName());
        response.setCreatedAt(book.getCreatedAt());
        response.setUpdatedAt(book.getUpdatedAt());
        return response;
    }
}