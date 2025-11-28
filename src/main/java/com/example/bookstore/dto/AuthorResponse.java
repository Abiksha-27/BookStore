package com.example.bookstore.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class AuthorResponse {
    private Long id;
    private String firstName;
    private String lastName;
    private String fullName;
    private String nationality;
    private LocalDate birthDate;
    private String email;
    private Integer bookCount;
}