package articles.management.articlesmanagement.controller;

import articles.management.articlesmanagement.dto.article.ArticleCreateRequestDto;
import articles.management.articlesmanagement.dto.article.ArticleDto;
import articles.management.articlesmanagement.dto.user.UserTopThreeAuthorDto;
import articles.management.articlesmanagement.service.ArticleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/articles")
@RequiredArgsConstructor
@Tag(name = "Articles", description = "Get/create/getTopThreeAuthors")
public class ArticleController {

    private final ArticleService articleService;

    @Operation(summary = "Get articles", description = "Get all articles, receives Pageable.")
    @GetMapping
    public Page<ArticleDto> getArticles(Pageable pageable) {
        return articleService.getAll(pageable);
    }

    @Operation(summary = "Create a new article",
            description = "A Logged user can create an article.")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ArticleDto createArticle(Authentication authentication,
                                    @RequestBody @Valid ArticleCreateRequestDto requestDto) {
        return articleService.createArticle(authentication, requestDto);
    }

    @Operation(summary = "Get top 3 author",
            description = "An admin can get the top 3 authors "
                    + "by the number of articles posted in the last 50 days.")
    @GetMapping("/topThree")
    @PreAuthorize("hasRole('ADMIN')")
    public UserTopThreeAuthorDto getTopThreeAuthors() {
        return articleService.getTopThreeAuthor();
    }

}
