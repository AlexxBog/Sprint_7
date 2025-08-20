import io.qameta.allure.Description;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import services.OrderService;

import static config.Endpoints.URL;


public class OrdersRetrievalTest {

    @BeforeEach
    public void setUp() {
        RestAssured.baseURI = URL;
    }

    @Test
    @DisplayName("Получение списка заказов")
    @Description("Проверка получения полного перечня заказов в системе")
    public void testOrdersListRetrieval() {
        OrderService orderService = new OrderService();
        Response response = orderService.retrieveOrders();
        orderService.verifyOrdersList(response);
    }
}
