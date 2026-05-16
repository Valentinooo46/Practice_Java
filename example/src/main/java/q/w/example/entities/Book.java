package q.w.example.entities;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "books")
@Data
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 200, nullable = false)
    private String title;

    @Column(length = 150, nullable = false)
    private String author;

    @Column(length = 20, nullable = false)
    private String isbn;

    @Column(nullable = false)
    private Integer year;

    @Column(length = 100)
    private String publisher;

    @Column(length = 50)
    private String genre;

    @Column
    private Integer pages;

    @Column
    private Boolean available = true;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}