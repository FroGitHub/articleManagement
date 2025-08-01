package articles.management.articlesmanagement;

import articles.management.articlesmanagement.dto.user.UserLoginDto;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class Util {
    public static String getUserToken() {
        UserLoginDto loginDto = new UserLoginDto();
        loginDto.setUsername("user");
        loginDto.setPassword("securePassword123");

        return RestAssured
                .given()
                    .contentType(ContentType.JSON)
                    .body(loginDto)
                .when()
                    .post("/auth/login")
                .then()
                    .statusCode(200)
                .extract()
                    .path("token");
    }

    public static String getAdminToken() {
        UserLoginDto loginDto = new UserLoginDto();
        loginDto.setUsername("admin");
        loginDto.setPassword("securePassword123");

        return RestAssured
                .given()
                    .contentType(ContentType.JSON)
                    .body(loginDto)
                .when()
                    .post("/auth/login")
                .then()
                    .statusCode(200)
                .extract()
                    .path("token");
    }
}
