package articles.management.articlesmanagement.service.impl;

import articles.management.articlesmanagement.dto.article.ArticleCreateRequestDto;
import articles.management.articlesmanagement.dto.article.ArticleDto;
import articles.management.articlesmanagement.dto.user.UserTopThreeAuthorDto;
import articles.management.articlesmanagement.dto.user.UserWithNumberOfArticlesDto;
import articles.management.articlesmanagement.exception.exceptions.EntityNotFoundException;
import articles.management.articlesmanagement.mapper.ArticleMapper;
import articles.management.articlesmanagement.mapper.UserMapper;
import articles.management.articlesmanagement.model.Article;
import articles.management.articlesmanagement.model.User;
import articles.management.articlesmanagement.repository.ArticleRepository;
import articles.management.articlesmanagement.repository.UserRepository;
import articles.management.articlesmanagement.service.ArticleService;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ArticleServiceImpl implements ArticleService {

    private final ArticleRepository articleRepository;
    private final ArticleMapper articleMapper;

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public Page<ArticleDto> getAll(Pageable pageable) {
        return articleRepository.findAll(pageable).map(articleMapper::toDto);
    }

    @Override
    public ArticleDto createArticle(Authentication authentication,
                                    ArticleCreateRequestDto requestDto) {

        User user = (User) authentication.getPrincipal();

        User dbUser = userRepository.findByUsername(user.getUsername())
                .orElseThrow(() -> new EntityNotFoundException(
                        "User not found: "
                                + user.getUsername()));

        Article article = articleMapper.toObj(requestDto);
        article.setAuthor(dbUser);
        article.setPublishingDate(LocalDate.now());

        Article saved = articleRepository.save(article);
        return articleMapper.toDto(saved);
    }

    @Override
    public UserTopThreeAuthorDto getTopThreeAuthor() {
        LocalDate cutoffDate = LocalDate.now().minusDays(50);

        List<UserWithNumberOfArticlesDto> sortedUsers
                = userRepository.findAllWithArticlesFromLastDays(cutoffDate)
                .stream()
                .sorted(Comparator.comparing(
                        (User user) -> user.getArticles().size()).reversed())
                .map(userMapper::toUserWithNumberOfArticlesDto)
                .toList();

        UserWithNumberOfArticlesDto first = getPosition(0, sortedUsers);
        UserWithNumberOfArticlesDto second = getPosition(1, sortedUsers);
        UserWithNumberOfArticlesDto third = getPosition(2, sortedUsers);;

        return new UserTopThreeAuthorDto(first, second, third);
    }

    private UserWithNumberOfArticlesDto getPosition(int position,
                                                    List<UserWithNumberOfArticlesDto>
                                                            list) {
        return list.size() > position ? list.get(position) : null;
    }
}
