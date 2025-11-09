package ru.yandex.praktikum.courier.order;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import ru.yandex.praktikum.courier.util.EvnConfig;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.notNullValue;
import static ru.yandex.praktikum.courier.util.EvnConfig.*;

public class OrderStep {
    @Step("Создание заказа")
    public Response creatingOrder(Order order){
        return given()
                .spec(EvnConfig.baseSpecific())
                .body(order)
                .when()
                .post(CREATING_AN_ORDER_ENDPOINT);
    }
    @Step("Отменить заказ")
    public Response cancelOrder(String trackNomer){
        return given()
                .spec(EvnConfig.baseSpecific())
                .queryParam("track", trackNomer)
                .when()
                .put(CANCEL_ODER_ENDPOINT);
    }
    @Step("Список заказов")
    public Response listOfOrders(){
        return given()
                .spec(EvnConfig.baseSpecific())
                .get(ORDER_LIST_ENDPOINT);
    }

    @Step("Проверка, что статус ответа равен {status} и поле 'track' не пустое")
    public void verifyResponseTrackNotNullValue(Response response, int status){
        response.then()
                .statusCode(status)
                .assertThat().
                body("track", notNullValue());
    }

    @Step("Проверка, что статус ответа равен {status} и поле 'orders' не пустое")
    public void verifyResponseOrdersNotNullValue(Response response, int status){
        response.then()
                .statusCode(status)
                .assertThat().
                body("orders", notNullValue());
    }
}
