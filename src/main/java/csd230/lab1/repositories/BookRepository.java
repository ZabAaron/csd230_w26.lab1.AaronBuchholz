package csd230.lab1.repositories;

import csd230.lab1.entities.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<BookEntity, Long> {

  // Fix: Return BookEntity, not Book POJO
  List<BookEntity> findByIsbn(String isbn);

  // Fix: Return Optional<BookEntity> (Spring Data JPA standard)
  Optional<BookEntity> findById(long id);

  // Fix: Return BookEntity
  List<BookEntity> findByTitle(String title);

  // Fix: Return BookEntity
  List<BookEntity> findByAuthor(String author);

  // Fix: Return BookEntity
  List<BookEntity> findByTitleLike(String keyword);

  // This one is already correct
  @Query("SELECT b FROM BookEntity b WHERE b.author LIKE %:authorName% AND b.copies > :minCopies")
  List<BookEntity> findByAvailableByAuthor(@Param("authorName") String authorName, @Param("minCopies") int minCopies);
}