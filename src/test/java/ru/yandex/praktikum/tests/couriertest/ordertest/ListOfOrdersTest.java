package ru.yandex.praktikum.tests.couriertest.ordertest;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.Test;
import ru.yandex.praktikum.courier.order.OrderStep;

import static org.apache.http.HttpStatus.SC_OK;

public class ListOfOrdersTest {

    @Test
    @DisplayName("Проверка того, что список заказов возвращается в теле ответа")
    @Description("При получении списка заказов, код ответа 200 и в теле ответа не пустое")
    public void checkingThatListOrdersIsReturnedInTheResponseBody(){
        OrderStep functional =  new OrderStep();
        Response response = functional.listOfOrders();
        functional.verifyResponseOrdersNotNullValue(response, SC_OK);
    }
}