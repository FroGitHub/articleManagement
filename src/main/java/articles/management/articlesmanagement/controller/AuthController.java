package articles.management.articlesmanagement.controller;

import articles.management.articlesmanagement.dto.user.UserDto;
import articles.management.articlesmanagement.dto.user.UserLoginDto;
import articles.management.articlesmanagement.dto.user.UserRegistrationRequestDto;
import articles.management.articlesmanagement.dto.user.UserResponseLoginDto;
import articles.management.articlesmanagement.security.AuthenticationService;
import articles.management.articlesmanagement.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "Register/login")
public class AuthController {

    private final UserService userService;
    private final AuthenticationService authenticationService;

    @Operation(summary = "Register")
    @PostMapping("/registration")
    public UserDto register(@ModelAttribute @Valid UserRegistrationRequestDto request) {
        return userService.register(request);
    }

    @Operation(summary = "Login", description = "Login and getting JWT token")
    @PostMapping("/login")
    public UserResponseLoginDto login(@RequestBody UserLoginDto userLoginDto) {
        return authenticationService.authenticate(userLoginDto);
    }

}
