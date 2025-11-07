package ru.yandex.praktikum.courier;

import java.security.SecureRandom;

public class CourierGenerator {
    private static final String ALPHABET= "abcdefghijklmnopqrstuvwxyz";
    private static final String NUMBERS = "123456789";
    private static final SecureRandom random = new SecureRandom();

    public static String generateCourierLogin() {
        return generateRandom(5, ALPHABET);
    }
    public static String generateCourierPassword() {
        return generateRandom(4, NUMBERS);
    }
    public static String generateCourierFirstName() {
        return generateRandom(5, ALPHABET);
    }

    public static String generateRandom(int length, String set){
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int index = random.nextInt(set.length());
            sb.append(set.charAt(index));
        }
        return sb.toString();
    }
}
