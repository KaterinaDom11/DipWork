package ru.iteco.fmhandroid.ui.utils;

import com.github.javafaker.Faker;

import java.util.Locale;

public class DataHelper {
    private static final Faker faker = new Faker(new Locale("en"));

    public static String login() {
        return "login2";
    }

    public static String password() {
        return "password2";
    }

    public static String invalidLogin() {
        return String.valueOf(faker.name().username());
    }

    public static String invalidPassword() {
        return String.valueOf(faker.random());
    }


    public static String addDescription() { // случайное описание
        return faker.lorem().sentence();
    }

}

