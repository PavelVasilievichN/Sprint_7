package ru.yandex.praktikum.courier.util;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class EvnConfig {
    public static final String BASE_URL = "https://qa-scooter.praktikum-services.ru/";
    public static final String COURIER_CREATION_ENDPOINT = "/api/v1/courier";
    public static final String COURIER_LOGIN_ENDPOINT = "/api/v1/courier/login";
    public static final String DELETE_COURIER_ENDPOINT = "/api/v1/courier/";
    public static final String CREATING_AN_ORDER_ENDPOINT = "/api/v1/orders";
    public static final String CANCEL_ODER_ENDPOINT = "/api/v1/orders/cancel";
    public static final String ORDER_LIST_ENDPOINT = "/api/v1/orders";

    public static RequestSpecification baseSpecific() {
        return new RequestSpecBuilder()
                .setBaseUri(BASE_URL)
                .setContentType(ContentType.JSON)
                .build();
    }
}
