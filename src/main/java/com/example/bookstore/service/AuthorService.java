package com.example.bookstore.service;

import com.example.bookstore.dto.AuthorRequest;
import com.example.bookstore.dto.AuthorResponse;
import com.example.bookstore.dto.BookResponse;
import com.example.bookstore.exception.ResourceNotFoundException;
import com.example.bookstore.model.Author;
import com.example.bookstore.repository.AuthorRepository;
import com.example.bookstore.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuthorService {
    
    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;
    
    public List<AuthorResponse> getAllAuthors() {
        return authorRepository.findAll()
                .stream()
                .map(this::mapToAuthorResponse)
                .collect(Collectors.toList());
    }
    
    public AuthorResponse getAuthorById(Long id) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + id));
        return mapToAuthorResponse(author);
    }
    
    @Transactional
    public AuthorResponse createAuthor(AuthorRequest authorRequest) {
        Author author = new Author();
        author.setFirstName(authorRequest.getFirstName());
        author.setLastName(authorRequest.getLastName());
        author.setNationality(authorRequest.getNationality());
        author.setBirthDate(authorRequest.getBirthDate());
        author.setEmail(authorRequest.getEmail());
        
        Author savedAuthor = authorRepository.save(author);
        return mapToAuthorResponse(savedAuthor);
    }
    
    @Transactional
    public AuthorResponse updateAuthor(Long id, AuthorRequest authorRequest) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + id));
        
        author.setFirstName(authorRequest.getFirstName());
        author.setLastName(authorRequest.getLastName());
        author.setNationality(authorRequest.getNationality());
        author.setBirthDate(authorRequest.getBirthDate());
        author.setEmail(authorRequest.getEmail());
        
        Author updatedAuthor = authorRepository.save(author);
        return mapToAuthorResponse(updatedAuthor);
    }
    
    @Transactional
    public void deleteAuthor(Long id) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + id));
        
        // Check if author has books before deletion
        if (!author.getBooks().isEmpty()) {
            throw new IllegalArgumentException("Cannot delete author with existing books. Please delete or reassign the books first.");
        }
        
        authorRepository.delete(author);
    }
    
    public List<AuthorResponse> searchAuthors(String keyword) {
        return authorRepository.findByLastNameContainingIgnoreCase(keyword)
                .stream()
                .map(this::mapToAuthorResponse)
                .collect(Collectors.toList());
    }
    
    public List<AuthorResponse> getAuthorsByNationality(String nationality) {
        return authorRepository.findByNationality(nationality)
                .stream()
                .map(this::mapToAuthorResponse)
                .collect(Collectors.toList());
    }
    
    public List<AuthorResponse> getAuthorsWithBooks() {
        return authorRepository.findAuthorsWithBooks()
                .stream()
                .map(this::mapToAuthorResponse)
                .collect(Collectors.toList());
    }
    
    public List<BookResponse> getBooksByAuthor(Long authorId) {
        if (!authorRepository.existsById(authorId)) {
            throw new ResourceNotFoundException("Author not found with id: " + authorId);
        }
        
        return bookRepository.findByAuthorId(authorId)
                .stream()
                .map(this::mapToBookResponse)
                .collect(Collectors.toList());
    }
    
    private AuthorResponse mapToAuthorResponse(Author author) {
        AuthorResponse response = new AuthorResponse();
        response.setId(author.getId());
        response.setFirstName(author.getFirstName());
        response.setLastName(author.getLastName());
        response.setFullName(author.getFullName());
        response.setNationality(author.getNationality());
        response.setBirthDate(author.getBirthDate());
        response.setEmail(author.getEmail());
        response.setBookCount(author.getBooks() != null ? author.getBooks().size() : 0);
        return response;
    }
    
    private BookResponse mapToBookResponse(com.example.bookstore.model.Book book) {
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