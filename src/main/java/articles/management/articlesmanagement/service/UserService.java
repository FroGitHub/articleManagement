package articles.management.articlesmanagement.service;

import articles.management.articlesmanagement.dto.user.UserDto;
import articles.management.articlesmanagement.dto.user.UserRegistrationRequestDto;

public interface UserService {

    UserDto register(UserRegistrationRequestDto userRegistrationRequestDto);

}
