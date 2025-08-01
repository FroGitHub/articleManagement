package articles.management.articlesmanagement.article;

import articles.management.articlesmanagement.Util;
import articles.management.articlesmanagement.dto.article.ArticleCreateRequestDto;
import articles.management.articlesmanagement.dto.article.ArticleDto;
import articles.management.articlesmanagement.dto.user.UserTopThreeAuthorDto;
import articles.management.articlesmanagement.dto.user.UserWithNumberOfArticlesDto;
import articles.management.articlesmanagement.mapper.ArticleMapper;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.*;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;

import java.time.LocalDate;
import java.util.List;

import static org.hamcrest.Matchers.equalTo;
import static org.skyscreamer.jsonassert.JSONAssert.assertEquals;

@AutoConfigureMockMvc
@ActiveProfiles("test")
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class ArticleControllerTest {

    @LocalServerPort
    private int port;

    @BeforeEach
    public void setUp() {
        RestAssured.port = port;
    }

    @Test
    @DisplayName("Should create article successfully")
    @Sql(scripts = {"classpath:database/user/delete-users-roles.sql",
            "classpath:database/user/create-roles.sql",
            "classpath:database/user/create-user.sql"},
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = {"classpath:database/article/delete-articles.sql",
            "classpath:database/user/delete-users-roles.sql"},
            executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    public void createArticle_validCredentials_returnsArticleDto() {
        ArticleCreateRequestDto requestDto = new ArticleCreateRequestDto();
        requestDto.setTitle("article title");
        requestDto.setContent("article content");

        RestAssured
                .given()
                    .header("Authorization", "Bearer " + Util.getUserToken())
                    .contentType(ContentType.JSON)
                    .body(requestDto)
                .when()
                    .post("/articles")
                .then()
                    .statusCode(201)
                    .body("title", equalTo(requestDto.getTitle()))
                    .body("content", equalTo(requestDto.getContent()))
                    .body("publishingDate",
                            equalTo(ArticleMapper.formatIso(LocalDate.now())))
                .body("author.username", equalTo("user"));
    }

    @Test
    @DisplayName("Should`nt create article successfully bcf title longer 100")
    @Sql(scripts = {"classpath:database/user/delete-users-roles.sql",
            "classpath:database/user/create-roles.sql",
            "classpath:database/user/create-user.sql"},
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = "classpath:database/user/delete-users-roles.sql",
            executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    public void createArticle_notValidCredentials_returnsValidationException() {
        ArticleCreateRequestDto requestDto = new ArticleCreateRequestDto();
        requestDto.setTitle("article title many many many many many many many many " +
                "many many many many many many many many many many many many");
        requestDto.setContent("article content");

        RestAssured
                .given()
                    .header("Authorization", "Bearer " + Util.getUserToken())
                    .contentType(ContentType.JSON)
                    .body(requestDto)
                .when()
                    .post("/articles")
                .then()
                    .statusCode(400);
    }

    @Test
    @DisplayName("Should`nt create article successfully bcf null fields")
    @Sql(scripts = {"classpath:database/user/delete-users-roles.sql",
            "classpath:database/user/create-roles.sql",
            "classpath:database/user/create-user.sql"},
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = "classpath:database/user/delete-users-roles.sql",
            executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    public void createArticle_notValidCredentials_returnsException() {
        ArticleCreateRequestDto requestDto = new ArticleCreateRequestDto();

        RestAssured
                .given()
                .header("Authorization", "Bearer " + Util.getUserToken())
                .contentType(ContentType.JSON)
                .body(requestDto)
                .when()
                .post("/articles")
                .then()
                .statusCode(400);
    }

    @Test
    @DisplayName("Should`nt create article successfully bcf null fields")
    @Sql(scripts = {"classpath:database/user/delete-users-roles.sql",
            "classpath:database/user/create-roles.sql",
            "classpath:database/user/create-user.sql",
            "classpath:database/article/create-article.sql"},
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = "classpath:database/user/delete-users-roles.sql",
            executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    public void getArticle_successGetting_returnsPageArticlesDto() {
        List<ArticleDto> content = RestAssured
                .given()
                    .contentType(ContentType.JSON)
                .when()
                    .get("/articles")
                .then()
                    .statusCode(200)
                .extract()
                    .body()
                    .jsonPath()
                    .getList("content", ArticleDto.class);

        Assertions.assertEquals(content.size(), 1);
        Assertions.assertEquals(content.get(0).getTitle(),
                "Test Article");
        Assertions.assertEquals(content.get(0).getContent(),
                "This is a sample article content.");
        Assertions.assertEquals(content.get(0).getAuthor().username(),
                "user");
    }

    @Test
    @DisplayName("Should`nt create article successfully bcf null fields")
    @Sql(scripts = {"classpath:database/user/delete-users-roles.sql",
            "classpath:database/user/create-roles.sql",
            "classpath:database/user/create-user.sql"},
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = "classpath:database/user/delete-users-roles.sql",
            executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    public void getTopThreeAuthors_noAccess_returnsException() {
        ArticleCreateRequestDto requestDto = new ArticleCreateRequestDto();

        RestAssured
                .given()
                    .header("Authorization", "Bearer " + Util.getUserToken())
                    .contentType(ContentType.JSON)
                    .body(requestDto)
                .when()
                    .get("/articles/topThree")
                .then()
                    .statusCode(409);
    }

    @Test
    @DisplayName("Should`nt create article successfully bcf null fields")
    @Sql(scripts = {"classpath:database/user/delete-users-roles.sql",
            "classpath:database/user/create-roles.sql",
            "classpath:database/user/create-admin-user.sql",
            "classpath:database/user/create-three-users.sql",
            "classpath:database/article/create-many-articles.sql"},
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = {"classpath:database/user/delete-users-roles.sql",
            "classpath:database/article/delete-articles.sql"},
            executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    public void getTopThreeAuthors_access_returnsTopThreeAuthor() {

        UserTopThreeAuthorDto topThree = RestAssured
                .given()
                    .header("Authorization", "Bearer " + Util.getAdminToken())
                    .contentType(ContentType.JSON)
                .when()
                    .get("/articles/topThree")
                .then()
                    .statusCode(200)
                .extract()
                    .as(UserTopThreeAuthorDto.class);

        compareResultTopThree(topThree.firstPlace(), 2, "user1", 3);
        compareResultTopThree(topThree.secondPlace(), 3, "user2", 2);
        compareResultTopThree(topThree.thirdPlace(), 4, "user3", 1);
    }

    private void compareResultTopThree(UserWithNumberOfArticlesDto user,
                                       long id,
                                       String username,
                                       int numberOfArticles) {
        Assertions.assertEquals(user.id(), id);
        Assertions.assertEquals(user.username(), username);
        Assertions.assertEquals(user.numberOfArticles(), numberOfArticles);
    }
}
