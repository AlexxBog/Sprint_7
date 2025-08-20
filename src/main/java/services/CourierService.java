package services;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import domain.CourierRegistration;
import domain.CourierAuth;

import static config.Endpoints.*;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;
import static io.restassured.RestAssured.*;

public class CourierService {

    @Step("Создание учетной записи курьера")
    public Response registerCourier(String login, String pass, String name) {
        CourierRegistration courier = new CourierRegistration(login, pass, name);
        return given()
                .header("Content-type", "application/json")
                .body(courier)
                .when()
                .post(COURIER_CREATE);
    }
    @Step("Авторизация курьера в системе")
    public Response authenticateCourier(String login, String pass) {
        CourierAuth loginCourier = new CourierAuth(login, pass);
        return given()
                .header("Content-type", "application/json")
                .body(loginCourier)
                .when()
                .post(COURIER_LOGIN);
    }
    @Step("Получение идентификатора курьера")
    public Integer getCourierIdentifier(String login, String pass) {
        return authenticateCourier(login, pass)
                .body()
                .as(CourierRegistration.class)
                .getId();
    }
    @Step("Удаление учетной записи курьера")
    public Response deleteCourier(String login, String pass) {
        return given()
                .header("Content-type", "application/json")
                .when()
                .delete(prepareDeleteRequest(getCourierIdentifier(login, pass)));
    }
    @Step("Подготовка запроса на удаление")
    public String prepareDeleteRequest(Integer courierID) {
        return COURIER_DEL + courierID;
    }
    @Step("Проверка успешной регистрации")
    public void verifySuccessfulRegistration(Response response) {
        response
                .then()
                .statusCode(201)
                .and()
                .assertThat()
                .body("ok", equalTo(true));
    }
    @Step("Проверка успешного удаления")
    public void verifySuccessfulRemoval(Response response) {
        response
                .then()
                .statusCode(200)
                .and()
                .assertThat()
                .body("ok", equalTo(true));
    }
    @Step("Проверка конфликта при регистрации")
    public void verifyRegistrationConflict(Response response) {
        response.then()
                .statusCode(409)
                .and()
                .assertThat()
                .body("message", equalTo("Этот логин уже используется. Попробуйте другой."));
    }
    @Step("Проверка недостаточных данных для регистрации")
    public void verifyInsufficientRegistrationData(Response response) {
        response.then()
                .statusCode(400)
                .and()
                .assertThat()
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }
    @Step("Проверка наличия идентификатора при авторизации")
    public void verifyIdentifierPresence(Response response) {
        response.then()
                .statusCode(200)
                .and()
                .assertThat()
                .body("id", notNullValue());
    }
    @Step("Проверка неверных учетных данных")
    public void verifyInvalidCredentials(Response response) {
        response.then()
                .statusCode(404)
                .assertThat()
                .body("message", equalTo("Учетная запись не найдена"));
    }
    @Step("Проверка отсутствия данных для входа")
    public void verifyMissingLoginData(Response response) {
        response.then()
                .statusCode(400)
                .assertThat()
                .body("message", equalTo("Недостаточно данных для входа"));
    }
}
