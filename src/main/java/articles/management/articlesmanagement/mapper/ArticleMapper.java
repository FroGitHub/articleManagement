package articles.management.articlesmanagement.mapper;

import articles.management.articlesmanagement.config.MapperConfig;
import articles.management.articlesmanagement.dto.article.ArticleCreateRequestDto;
import articles.management.articlesmanagement.dto.article.ArticleDto;
import articles.management.articlesmanagement.model.Article;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(config = MapperConfig.class)
public interface ArticleMapper {

    ArticleDto toDto(Article article);

    @AfterMapping
    default void setDateInIso8601(Article article,
                                  @MappingTarget ArticleDto articleDto) {
        articleDto.setPublishingDate(
                formatIso(article.getPublishingDate())
        );
    }

    static String formatIso(LocalDate date) {
        ZonedDateTime zonedDateTime = date.atStartOfDay(ZoneId.systemDefault());
        return zonedDateTime.format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);
    }

    Article toObj(ArticleCreateRequestDto requestDto);
}
