package ru.iteco.fmhandroid.ui.pages;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;

import ru.iteco.fmhandroid.ui.locators.ОurMissionLocator;
public class OurMissionPage {

    MainScreen mainScreen = new MainScreen();

    public OurMissionPage verifyHeadingMission() { // проверка заголовка Главное - жить любя
        mainScreen.our_mission();
        onView(ОurMissionLocator.TITLE_MISSION).check(matches(isDisplayed()));
        return this;
    }


    public OurMissionPage headingQuoteMission() { // открыть цитату и проверить олписание
        verifyHeadingMission();
        onView(ОurMissionLocator.TEXT_TWO).check(matches(isDisplayed())).perform(click());
        onView(ОurMissionLocator.DESCRIPTION_TWO).check(matches(isDisplayed()));

        return this;

    }


}

