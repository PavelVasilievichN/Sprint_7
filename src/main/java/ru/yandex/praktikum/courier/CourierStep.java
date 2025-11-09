package ru.yandex.praktikum.courier;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import ru.yandex.praktikum.courier.util.EvnConfig;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;
import static ru.yandex.praktikum.courier.util.EvnConfig.*;


public class CourierStep {
    @Step("Создание курьера")
    public Response creatingCourier(Courier courier){
        return given()
                .spec(EvnConfig.baseSpecific())
                .body(courier)
                .when()
                .post(COURIER_CREATION_ENDPOINT);
    }
    @Step("Логин курьера")
    public Response loginCourier(Courier courier){
        return given()
                .spec(EvnConfig.baseSpecific())
                .body(courier)
                .when()
                .post(COURIER_LOGIN_ENDPOINT);
    }
    @Step("Удалить курьера")
    public Response deleteCourier(String id){
        return  given()
                .spec(EvnConfig.baseSpecific())
                .when()
                .delete(DELETE_COURIER_ENDPOINT + id);
    }

    @Step("Проверка, что статус ответа равен {status} и сообщение {expectedMessage}")
    public void verifyErrorResponse(Response response, int status, String expectedMessage) {
        response.then().
                statusCode(status)
                .assertThat()
                .body("message", equalTo(expectedMessage));
    }

    @Step("Проверка, что статус ответа равен {status} и тело {ok: true}")
    public void verifyResponseOk(Response response, int status, boolean isOk) {
        response.then().
                statusCode(status)
                .assertThat()
                .body("ok", is(isOk));
    }

    @Step("Проверка, что статус ответа равен {status} и поле 'id' не пустое")
    public void verifyResponseFieldIdNotNullValue(Response response, int status){
        response.then()
                .statusCode(status)
                .assertThat().
                body("id", notNullValue());
    }

}
