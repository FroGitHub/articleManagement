package articles.management.articlesmanagement.dto.article;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ArticleCreateRequestDto {

    @NotBlank(message = "Title should be filled")
    @Size(max = 100, message = "Title should`nt be longer 100 chars")
    private String title;

    @NotBlank(message = "Content should be filled")
    private String content;
}
