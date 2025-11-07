package ru.yandex.praktikum.courier.order;

import java.util.List;

public class OrderData {

    public static Order creatingAnOrderWithBlackScooter(){
        return new Order("Иван",
                "Иванович",
                "Москва, Советская ул., д. 15",
                "Александровский сад",
                "+7 969 355 35 35",
                "4",
                "2025-11-06",
                "Жду с нетерпением.",
                List.of("BLACK"));
    }

    public static Order creatingAnOrderWithGreyScooter(){
        return new Order("Петр",
                "Карпухин",
                "Москва, Медовая ул., д. 102",
                "Алтуфьево",
                "+7 911 355 35 35",
                "4",
                "2025-11-07",
                "Привозите скорее.",
                List.of("GREY"));
    }
    public static Order creatingAnOrderWithBlackAndGreyScooter(){
        return new Order("Ольга",
                "Коншина",
                "Москва, Ленина ул., д. 159",
                "Лесная",
                "+7 999 555 05 35",
                "4",
                "2025-11-06",
                "Не забудьте самокат :).",
                List.of("BLACK", "GREY"));
    }

    public static Order creatingAnOrderWithoutScooterColor(){
        return new Order("Степан",
                "Разин",
                "Москва, Морская ул., д. 12",
                "Арбатская",
                "+7 917 000 35 35",
                "4",
                "2025-11-08",
                "Жду с нетерпением.",
                List.of());
    }
}
