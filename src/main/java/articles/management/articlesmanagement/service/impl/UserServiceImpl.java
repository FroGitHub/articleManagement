package articles.management.articlesmanagement.service.impl;

import articles.management.articlesmanagement.dto.user.UserDto;
import articles.management.articlesmanagement.dto.user.UserRegistrationRequestDto;
import articles.management.articlesmanagement.exception.exceptions.RegistrationException;
import articles.management.articlesmanagement.mapper.UserMapper;
import articles.management.articlesmanagement.model.Role;
import articles.management.articlesmanagement.model.User;
import articles.management.articlesmanagement.repository.RoleRepository;
import articles.management.articlesmanagement.repository.UserRepository;
import articles.management.articlesmanagement.service.UserService;
import jakarta.persistence.EntityNotFoundException;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserDto register(UserRegistrationRequestDto userRegistrationRequestDto) {
        if (userRepository.existsByUsername(userRegistrationRequestDto.getUsername())) {
            throw new RegistrationException(
                    "User already exists with username: "
                            + userRegistrationRequestDto.getUsername()
            );
        }
        User user = userMapper.toModel(userRegistrationRequestDto);
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        Role role = roleRepository.findByName(Role.RoleName.ROLE_USER)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Role is not found: " + Role.RoleName.ROLE_USER)
                );
        user.setRoles(Set.of(role));

        return userMapper.toDto(userRepository.save(user));
    }
}
