package articles.management.articlesmanagement.repository;

import articles.management.articlesmanagement.model.User;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByUsername(String username);

    @EntityGraph(attributePaths = "roles")
    Optional<User> findByUsername(String username);

    @Query("SELECT u FROM User u LEFT JOIN FETCH u.articles")
    List<User> findAllWithArticles();

    @Query("""
                SELECT DISTINCT u
                FROM User u
                LEFT JOIN FETCH u.articles a
                WHERE a.publishingDate >= :cutoffDate OR a.id IS NULL
                """)
    List<User> findAllWithArticlesFromLastDays(@Param("cutoffDate") LocalDate cutoffDate);
}
