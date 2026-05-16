package q.w.example.repo;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import q.w.example.entities.Book;
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    
}
