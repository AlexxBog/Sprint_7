import io.qameta.allure.Description;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Arrays;
import java.util.stream.Stream;
import java.util.List;


import static config.Endpoints.URL;

public class OrderCreationTest {

    @BeforeEach
    public void setUp() {
        RestAssured.baseURI = URL;
    }

    @ParameterizedTest
    @MethodSource("orderParam")
    @DisplayName("Создание заказа с различными параметрами")
    @Description(value = "Тестирование создания заказов с разными цветами")
    public void testOrderCreationWithVariousColors(String firstName, String lastName, String address, String metroStation, String phone, int rentTime, String deliveryDate, String comment, List<String> color) {
        services.OrderService orderSteps = new services.OrderService();
        orderSteps.createNewOrder(firstName, lastName, address, metroStation, phone, rentTime, deliveryDate, comment, color);
        Response createOrderResponse = orderSteps.createNewOrder(firstName, lastName, address, metroStation, phone, rentTime, deliveryDate, comment, color);
        orderSteps.verifyOrderCreation(createOrderResponse);
    }
    static Stream<Arguments> orderParam() {
        return Stream.of(
                Arguments.of("Alex", "Bog", "Ydarnikov, 142 apt.", "1", "+7 800 355 35 77", 5, "2020-06-06", "Saske, come back to Konoha", Arrays.asList("BLACK")),
                Arguments.of("Alex", "Bog", "Ydarnikov, 142 apt.", "1", "+7 800 355 35 77", 5, "2020-06-06", "Saske, come back to Konoha", Arrays.asList("GREY")),
                Arguments.of("Alex", "Bog", "Ydarnikov, 142 apt.", "1", "+7 800 355 35 77", 5, "2020-06-06", "Saske, come back to Konoha", Arrays.asList("BLACK", "GREY")),
                Arguments.of("Alex", "Bog", "Ydarnikov, 142 apt.", "1", "+7 800 355 35 77", 5, "2020-06-06", "Saske, come back to Konoha", Arrays.asList())
        );
    }
}
