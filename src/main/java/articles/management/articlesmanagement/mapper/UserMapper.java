package articles.management.articlesmanagement.mapper;

import articles.management.articlesmanagement.config.MapperConfig;
import articles.management.articlesmanagement.dto.user.UserDto;
import articles.management.articlesmanagement.dto.user.UserRegistrationRequestDto;
import articles.management.articlesmanagement.dto.user.UserWithNumberOfArticlesDto;
import articles.management.articlesmanagement.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = MapperConfig.class)
public interface UserMapper {
    UserDto toDto(User user);

    @Mapping(target = "numberOfArticles",
            expression = "java(user.getArticles().size())")
    UserWithNumberOfArticlesDto toUserWithNumberOfArticlesDto(User user);

    User toModel(UserRegistrationRequestDto userRegistrationRequestDto);
}
