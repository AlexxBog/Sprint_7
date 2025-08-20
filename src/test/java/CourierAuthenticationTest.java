import io.qameta.allure.Description;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import services.CourierService;

import static config.TestData.*;
import static config.Endpoints.URL;

public class CourierAuthenticationTest {
    CourierService courierSteps;

    @BeforeEach
    public void setUp() {
        RestAssured.baseURI = URL;
        courierSteps = new CourierService();
        courierSteps.registerCourier(RANDOM_LOGIN, RANDOM_PASSWORD, RANDOM_NAME);
    }

    @Test
    @DisplayName("Успешная авторизация курьера")
    @Description("Проверка входа в систему с корректными учетными данными")
    public void testSuccessfulAuthentication() {
        Response loginResponse = courierSteps.authenticateCourier(RANDOM_LOGIN, RANDOM_PASSWORD);
        courierSteps.verifyIdentifierPresence(loginResponse);
        Response responseDelete = courierSteps.deleteCourier(RANDOM_LOGIN, RANDOM_PASSWORD);
        courierSteps.verifySuccessfulRemoval(responseDelete);
    }

    @Test
    @DisplayName("Авторизация с неверным логином")
    @Description("Проверка входа с некорректным именем пользователя")
    public void testAuthenticationWithInvalidUsername() {
        Response wrongLoginResponse = courierSteps.authenticateCourier("wrongLogin", RANDOM_PASSWORD);
        courierSteps.verifyInvalidCredentials(wrongLoginResponse);
        Response responseDelete = courierSteps.deleteCourier(RANDOM_LOGIN, RANDOM_PASSWORD);
        courierSteps.verifySuccessfulRemoval(responseDelete);
    }

    @Test
    @DisplayName("Авторизация с неверным паролем")
    @Description("Проверка входа с некорректным паролем")
    public void testAuthenticationWithInvalidPassword() {
        Response wrongPassResponse = courierSteps.authenticateCourier(RANDOM_LOGIN, "987");
        courierSteps.verifyInvalidCredentials(wrongPassResponse);
        Response responseDelete = courierSteps.deleteCourier(RANDOM_LOGIN, RANDOM_PASSWORD);
        courierSteps.verifySuccessfulRemoval(responseDelete);
    }

    @Test
    @DisplayName("Авторизация без логина")
    @Description("Проверка входа без указания имени пользователя")
    public void testAuthenticationWithoutUsername() {
        Response withoutLoginResponse = courierSteps.authenticateCourier("", RANDOM_PASSWORD);
        courierSteps.verifyMissingLoginData(withoutLoginResponse);
        Response responseDelete = courierSteps.deleteCourier(RANDOM_LOGIN, RANDOM_PASSWORD);
        courierSteps.verifySuccessfulRemoval(responseDelete);
    }

    @Test
    @DisplayName("Авторизация без пароля")
    @Description("Проверка входа без указания пароля")
    public void testAuthenticationWithoutPassword() {
        Response withoutPassResponse = courierSteps.authenticateCourier(RANDOM_LOGIN, "");
        courierSteps.verifyMissingLoginData(withoutPassResponse);
        Response responseDelete = courierSteps.deleteCourier(RANDOM_LOGIN, RANDOM_PASSWORD);
        courierSteps.verifySuccessfulRemoval(responseDelete);
    }
}
