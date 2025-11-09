package ru.yandex.praktikum.tests.couriertest;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import ru.yandex.praktikum.courier.Courier;
import ru.yandex.praktikum.courier.CourierStep;

import static org.apache.http.HttpStatus.*;
import static ru.yandex.praktikum.courier.CourierGenerator.*;

public class CourierLoginTest {
    private String login;
    private String password;
    private String firstName;
    private String id;

    @Before
    public void setUp() {
        this.login = generateCourierLogin();
        this.password = generateCourierPassword();
        this.firstName = generateCourierFirstName();
    }

    CourierStep functional = new CourierStep();

    @Test
    @DisplayName("Проверка что курьер может авторизоваться")
    @Description("При авторизации курьера, код ответа 200 и тело ответа и тело ответа возвращает 'id' не пустое")
    public void checkingThatCourierCanLogIn(){
        functional.creatingCourier(new Courier(login, password, firstName));
        Response courierLogin = functional.loginCourier(new Courier(login, password, ""));
        functional.verifyResponseFieldIdNotNullValue(courierLogin, SC_OK);
        id = courierLogin.path("id").toString();
    }

    @Test
    @DisplayName("Проверка Авторизации только с логином")
    @Description("При авторизации курьера только с логином, код ответа 400 и тело ответа {message: Недостаточно данных для входа}")
    public void checkingAuthorizationFillingWithoutFieldPassword(){
        Response courierLogin = functional.loginCourier(new Courier(login, "", ""));
        functional.verifyErrorResponse(courierLogin, SC_BAD_REQUEST, "Недостаточно данных для входа");
    }

    @Test
    @DisplayName("Проверка Авторизация только с паролем")
    @Description("При авторизации курьера только с паролем, код ответа 400 и тело ответа {message: Недостаточно данных для входа}")
    public void checkingAuthorizationFillingWithoutFieldLogin(){
        Response courierLogin = functional.loginCourier(new Courier("", password, ""));
        functional.verifyErrorResponse(courierLogin, SC_BAD_REQUEST, "Недостаточно данных для входа");
    }

    @Test
    @DisplayName("Проверка Авторизация под несуществующим пользователем")
    @Description("При авторизации под несуществующим пользователем, код ответа 404 и тело ответа {message: Учетная запись не найдена}")
    public void checkingAuthorizationUnderNonExistentUser(){
        Response courierLogin = functional.loginCourier(new Courier(login, password, ""));
        functional.verifyErrorResponse(courierLogin, SC_NOT_FOUND, "Учетная запись не найдена");
    }

    @After
    public void tearDown(){
        if(id == null) return;
        functional.deleteCourier(id);
    }
}
