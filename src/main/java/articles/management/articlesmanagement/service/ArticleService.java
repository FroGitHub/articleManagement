package articles.management.articlesmanagement.service;

import articles.management.articlesmanagement.dto.article.ArticleCreateRequestDto;
import articles.management.articlesmanagement.dto.article.ArticleDto;
import articles.management.articlesmanagement.dto.user.UserTopThreeAuthorDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;

public interface ArticleService {
    Page<ArticleDto> getAll(Pageable pageable);

    ArticleDto createArticle(Authentication authentication,
                             ArticleCreateRequestDto requestDto);

    UserTopThreeAuthorDto getTopThreeAuthor();
}
