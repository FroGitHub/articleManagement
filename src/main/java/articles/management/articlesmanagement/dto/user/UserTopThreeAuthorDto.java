package articles.management.articlesmanagement.dto.user;

public record UserTopThreeAuthorDto(UserWithNumberOfArticlesDto firstPlace,
                                    UserWithNumberOfArticlesDto secondPlace,
                                    UserWithNumberOfArticlesDto thirdPlace) {
}
