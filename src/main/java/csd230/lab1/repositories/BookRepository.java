package csd230.lab1.repositories;

import csd230.lab1.entities.BookEntity;
import csd230.lab1.pojos.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BookRepository extends JpaRepository<BookEntity, Long> {



  List<Book> findByIsbn(String isbn);

  Book findById(long id);

  List<Book> findByTitle(String title);

  List<Book> findByAuthor(String author);

  List<Book> findByTitleLike(String keyword);

  @Query("SELECT b FROM BookEntity b WHERE b.author LIKE %:authorName% AND b.copies > :minCopies")
  List<BookEntity> findByAvailableByAuthor(@Param("authorName") String authorName, @Param("minCopies") int minCopies);

}