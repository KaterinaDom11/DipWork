package ru.iteco.fmhandroid.ui.pages;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isRoot;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import ru.iteco.fmhandroid.ui.locators.ОurMissionLocator;
import ru.iteco.fmhandroid.ui.pages.NewsPage;
import ru.iteco.fmhandroid.ui.locators.MainLocators;

public class MainScreen {

    public MainScreen verifyOnMainPage() { // проверка заголовка Новости на главной странице
        // onView(isRoot()).perform(waitDisplayed(MainLocators.MAIN_HEADING, 5000));

        // Проверяем, что заголовок виден
        onView(MainLocators.MAIN_HEADING).check(matches(isDisplayed()));// нашли Новости на главной и проверили видимость
        return this;
    }

    public AuthPage log_out() { // выход из авторизации
        onView(MainLocators.LOG_OUT_IMAGE)
                .check(matches(isDisplayed()))
                .perform(click());
        onView(MainLocators.LOG_OUT_BUTTON)
                .check(matches(isDisplayed()))
                .perform(click());
        return new AuthPage();
    }

    public NewsPage all_News_Head_News() { //Переход со странице Главная на страницу Новости через кнопку "Все новости"
        onView(MainLocators.ALL_NEWS)
                .perform(click());

        return new NewsPage().verifyOnNewsPage();
    }

    public OurMissionPage our_mission() { //Переход со странице Главная на страницу Цитаты
        onView(ОurMissionLocator.BUTTEFLY)
                .perform(click());

        return new OurMissionPage();
    }

}

