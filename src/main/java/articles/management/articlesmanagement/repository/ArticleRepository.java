package articles.management.articlesmanagement.repository;

import articles.management.articlesmanagement.model.Article;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArticleRepository extends JpaRepository<Article, Long> {
}
