package articles.management.articlesmanagement.auth;

import articles.management.articlesmanagement.dto.user.UserLoginDto;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;
import static org.hamcrest.Matchers.startsWith;
import static org.hamcrest.core.IsEqual.equalTo;

@AutoConfigureMockMvc
@ActiveProfiles("test")
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class AuthControllerTest {
    @LocalServerPort
    private int port;

    @BeforeEach
    void setUp() {
        RestAssured.port = port;
    }

    @Test
    @DisplayName("Should register user successfully")
    @Sql(scripts = {"classpath:database/user/delete-users-roles.sql",
            "classpath:database/user/create-roles.sql"},
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = "classpath:database/user/delete-users-roles.sql",
            executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    void register_validRequest_returnsUserResponseDto() {
        RestAssured
                .given()
                    .multiPart("username", "newUser")
                    .multiPart("password", "securePassword123")
                    .multiPart("repeatPassword", "securePassword123")
                .when()
                    .post("/auth/registration")
                .then()
                    .statusCode(200)
                    .body("username", equalTo("newUser"));
    }

    @Test
    @DisplayName("Should register user unsuccessfully bcf not password does`nt match")
    void register_notValidRequest_returnsValidException() {
        RestAssured
                .given()
                    .multiPart("username", "newUser")
                    .multiPart("password", "securePassword123")
                    .multiPart("repeatPassword", "bad")
                .when()
                    .post("/auth/registration")
                .then()
                    .statusCode(400);
    }

    @Test
    @DisplayName("Should register user unsuccessfully bcf user already exists")
    @Sql(scripts = {"classpath:database/user/delete-users-roles.sql",
            "classpath:database/user/create-roles.sql",
            "classpath:database/user/create-user.sql"},
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = "classpath:database/user/delete-users-roles.sql",
            executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    void register_notValidRequest_returnsException() {
        RestAssured
                .given()
                    .multiPart("username", "user")
                    .multiPart("password", "securePassword123")
                    .multiPart("repeatPassword", "securePassword123")
                .when()
                    .post("/auth/registration")
                .then()
                    .statusCode(400);
    }

    @Test
    @DisplayName("Should login user and return JWT token")
    @Sql(scripts = {"classpath:database/user/delete-users-roles.sql",
            "classpath:database/user/create-roles.sql",
            "classpath:database/user/create-user.sql"},
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = "classpath:database/user/delete-users-roles.sql",
            executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    void login_validCredentials_returnsJwtToken() {
        UserLoginDto loginDto = new UserLoginDto();
        loginDto.setUsername("user");
        loginDto.setPassword("securePassword123");

        RestAssured
                .given()
                    .contentType(ContentType.JSON)
                    .body(loginDto)
                .when()
                    .post("/auth/login")
                .then()
                    .statusCode(200)
                    .body("token", startsWith("eyJ"));
    }


    @Test
    @DisplayName("Should`nt login user and return JWT token")
    @Sql(scripts = {"classpath:database/user/delete-users-roles.sql",
            "classpath:database/user/create-roles.sql",
            "classpath:database/user/create-user.sql"},
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = "classpath:database/user/delete-users-roles.sql",
            executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    void login_notValidCredentials_returnsException() {
        UserLoginDto loginDto = new UserLoginDto();
        loginDto.setUsername("user");
        loginDto.setPassword("wrongPassword123");

        RestAssured
                .given()
                    .contentType(ContentType.JSON)
                    .body(loginDto)
                .when()
                    .post("/auth/login")
                .then()
                    .statusCode(401);
    }

    @Test
    @DisplayName("Should`nt register user bcf null fields")
    void register_notValidCredentials_returnsValidationException() {
        UserLoginDto loginDto = new UserLoginDto();
        RestAssured
                .given()
                    .contentType(ContentType.JSON)
                    .body(loginDto)
                .when()
                    .post("/auth/login")
                .then()
                    .statusCode(401);
    }
}
