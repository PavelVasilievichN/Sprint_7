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

public class CreatingCourierTest {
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
    @DisplayName("Проверка что можно создать курьера")
    @Description("При создании нового курьера, код ответа 201, тело ответа {ok: true},")
    public void checkCreatingCourier(){
        Response courier = functional.creatingCourier(new Courier(login, password, firstName));
        functional.verifyResponseOk(courier, SC_CREATED, true);
        Response courierId = functional.loginCourier(new Courier(login, password, ""));
        id = courierId.path("id").toString();
        courierId.then().statusCode(SC_OK);
    }

    @Test
    @DisplayName("Проверьте, можно ли создать двух одинаковых курьеров")
    @Description("При создании двух одинаковых курьеров и курьера с логином который уже есть, " +
            "код ответа 409 и тело ответа {message: Этот логин уже используется. Попробуйте другой.}")
    public void checkThatCanCreateTwoIdenticalCouriers(){
        functional.creatingCourier(new Courier(login, password, firstName));
        Response courierTwo = functional.creatingCourier(new Courier(login, password, firstName));
        functional.verifyErrorResponse(courierTwo, SC_CONFLICT, "Этот логин уже используется. Попробуйте другой.");
    }

    @Test
    @DisplayName("Проверка создания курьера без пароля")
    @Description("При создании курьера без пароля, код ответа 400 и {message: Недостаточно данных для создания учетной записи}")
    public void checkingTheCreationOfCourierWithoutPassword() {
        Response courier = functional.creatingCourier(new Courier(login, "", firstName));
        functional.verifyErrorResponse(courier, SC_BAD_REQUEST, "Недостаточно данных для создания учетной записи");
    }

    @Test
    @DisplayName("Проверка создания курьера без логина")
    @Description("При создании курьера без логина, код ответа 400 и тело ответа {message: Недостаточно данных для создания учетной записи}")
    public void checkingTheCreationOfCourierWithoutLogin() {
        Response courier = functional.creatingCourier(new Courier("", password, firstName));
        functional.verifyErrorResponse(courier, SC_BAD_REQUEST, "Недостаточно данных для создания учетной записи");
    }

    @Test
    @DisplayName("Проверка создания курьера без входных данных")
    @Description("При создании курьера без входных данных, код ответа 400 и тело ответа {message: Недостаточно данных для создания учетной записи}")
    public void checkingTheCreationOfCourierWithoutInputData() {
        Response courier = functional.creatingCourier(new Courier("", "", ""));
        functional.verifyErrorResponse(courier, SC_BAD_REQUEST, "Недостаточно данных для создания учетной записи");
    }

    @After
    public void tearDown(){
        if(id == null) return;
        functional.deleteCourier(id);
    }
}

