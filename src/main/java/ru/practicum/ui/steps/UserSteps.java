package ru.practicum.ui.steps;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import ru.practicum.ui.model.UserModel;

import static io.restassured.RestAssured.given;
import static ru.practicum.ui.data.UserData.*;

public class UserSteps {
    @Step("Create user")
    public static Response createUser(UserModel user) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(user)
                .when()
                .post(USER_CREATE_PATH)
                .then()
                .extract()
                .response();
    }

    @Step("Delete user")
    public static Response deleteCreatedUser(String token) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .header("Authorization", token)
                .delete(USER_DELETE_PATH);
    }
}
