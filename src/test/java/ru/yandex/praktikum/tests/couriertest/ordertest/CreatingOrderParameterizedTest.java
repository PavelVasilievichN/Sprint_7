package ru.yandex.praktikum.tests.couriertest.ordertest;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import ru.yandex.praktikum.courier.order.Order;
import ru.yandex.praktikum.courier.order.OrderData;
import ru.yandex.praktikum.courier.step.StepMethods;

@RunWith(Parameterized.class)
public class CreatingOrderParameterizedTest {
    private final Order order;
    private String trackNomer;

    StepMethods functional = new StepMethods();
    public CreatingOrderParameterizedTest(Order order) {
        this.order = order;
    }

    @Parameterized.Parameters
    public static Object[][] getOrderData(){
        return new Object[][]{
                {OrderData.creatingAnOrderWithBlackScooter()},
                {OrderData.creatingAnOrderWithGreyScooter()},
                {OrderData.creatingAnOrderWithBlackAndGreyScooter()},
                {OrderData.creatingAnOrderWithoutScooterColor()}
        };
    }

    @Test
    @DisplayName("Проверка, возможно ли создать заказ с разными значениями параметра цвета самоката")
    @Description("При создании заказа с разными значениями для ключа цвет самоката , код ответа 201 и тело ответа 'track: номер")
    public void checkingIfAnOrderIsCreatedWithDifferentValuesForTheScooterColorParameter(){
        Response creatingOrder = functional.creatingOrder(order);
        trackNomer = creatingOrder.path("track").toString();
        functional.verifyResponseTrackNotNullValue(creatingOrder, 201);
    }

    @After
    public void tearDown(){
        if (trackNomer == null) return;
        functional.cancelOrder(trackNomer);
    }
}
