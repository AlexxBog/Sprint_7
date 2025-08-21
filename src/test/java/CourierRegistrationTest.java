import io.qameta.allure.Description;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static config.TestData.*;
import static config.Endpoints.URL;

public class CourierRegistrationTest {

    services.CourierService courierSteps;

    @BeforeEach
    public void setUp() {
        RestAssured.baseURI = URL;
        courierSteps = new services.CourierService();
    }


    @Test
    @DisplayName("Успешная регистрация курьера")
    @Description("Проверка создания новой учетной записи курьера с корректными данными")
    public void testSuccessfulCourierRegistration() {
        Response responseCreate = courierSteps.registerCourier(RANDOM_LOGIN, RANDOM_PASSWORD, RANDOM_NAME);
        courierSteps.verifySuccessfulRegistration(responseCreate);
        Response responseDelete = courierSteps.deleteCourier(RANDOM_LOGIN, RANDOM_PASSWORD);
        courierSteps.verifySuccessfulRemoval(responseDelete);
    }

    @Test
    @DisplayName("Регистрация дубликата курьера")
    @Description("Проверка обработки попытки создания идентичных учетных записей")
    public void testDuplicateCourierRegistration() {
        courierSteps.registerCourier(RANDOM_LOGIN, RANDOM_PASSWORD, RANDOM_NAME);
        Response responseIdentical = courierSteps.registerCourier(RANDOM_LOGIN, RANDOM_PASSWORD, RANDOM_NAME);
        courierSteps.verifyRegistrationConflict(responseIdentical);
    }

    @Test
    @DisplayName("Регистрация с существующим логином")
    @Description("Проверка создания курьера с уже занятым логином")
    public void testRegistrationWithExistingUsername() {
        courierSteps.registerCourier(RANDOM_LOGIN, RANDOM_PASSWORD, RANDOM_NAME);
        Response responseExisting = courierSteps.registerCourier(RANDOM_LOGIN, RANDOM_PASSWORD, RANDOM_NAME);
        courierSteps.verifyRegistrationConflict(responseExisting);
        Response responseDelete = courierSteps.deleteCourier(RANDOM_LOGIN, RANDOM_PASSWORD);
        courierSteps.verifySuccessfulRemoval(responseDelete);
    }

    @Test
    @DisplayName("Регистрация без логина")
    @Description("Проверка создания курьера без указания логина")
    public void testRegistrationWithoutUsername() {
        Response responseWithoutLogin = courierSteps.registerCourier("", RANDOM_PASSWORD, RANDOM_NAME);
        courierSteps.verifyInsufficientRegistrationData(responseWithoutLogin);
    }

    @Test
    @DisplayName("Регистрация без пароля")
    @Description("Проверка создания курьера без указания пароля")
    public void testRegistrationWithoutPassword() {
        Response responseWithoutPass = courierSteps.registerCourier(RANDOM_LOGIN, "", RANDOM_NAME);
        courierSteps.verifyInsufficientRegistrationData(responseWithoutPass);
    }

    @Test
    @DisplayName("Регистрация без имени")
    @Description("Проверка создания курьера без указания имени")
    public void testRegistrationWithoutName() {
        Response responseWithoutName = courierSteps.registerCourier(RANDOM_LOGIN, RANDOM_PASSWORD, "");
        courierSteps.verifySuccessfulRegistration(responseWithoutName);
        Response responseDelete = courierSteps.deleteCourier(RANDOM_LOGIN, RANDOM_PASSWORD);
        courierSteps.verifySuccessfulRemoval(responseDelete);
    }

}
