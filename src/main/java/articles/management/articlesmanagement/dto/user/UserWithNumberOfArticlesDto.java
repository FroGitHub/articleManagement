package articles.management.articlesmanagement.dto.user;

public record UserWithNumberOfArticlesDto(Long id,
                                          String username,
                                          int numberOfArticles) {
}
