package services;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import domain.OrderRegistration;
import java.util.List;

import static config.Endpoints.ORDERS_LIST;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;

public class OrderService {

    @Step("Создание нового заказа")
    public Response createNewOrder(String firstName, String lastName, String address, String metroStation, String phone, int rentTime, String deliveryDate, String comment, List<String> color) {
        OrderRegistration order = new OrderRegistration(firstName, lastName, address, metroStation, phone, rentTime, deliveryDate, comment, color);
        return given()
                .header("Content-type", "application/json")
                .body(order)
                .when()
                .post(ORDERS_LIST);
    }
    @Step("Проверка создания заказа")
    public void verifyOrderCreation(Response response) {
        response
                .then()
                .statusCode(201)
                .and()
                .assertThat()
                .body("track", notNullValue());
    }
    @Step("Получение перечня заказов")
    public Response retrieveOrders() {
        return given()
                .header("Content-type", "application/json")
                .when()
                .get(ORDERS_LIST);
    }
    @Step("Проверка наличия списка заказов")
    public void verifyOrdersList(Response response) {
        response.then()
                .statusCode(200)
                .and()
                .assertThat()
                .body("orders", notNullValue());
    }
}
