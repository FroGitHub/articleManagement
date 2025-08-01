package articles.management.articlesmanagement.dto.article;

import articles.management.articlesmanagement.dto.user.UserDto;
import lombok.Data;

@Data
public class ArticleDto {
    private Long id;
    private String title;
    private String content;
    private String publishingDate;
    private UserDto author;

}
