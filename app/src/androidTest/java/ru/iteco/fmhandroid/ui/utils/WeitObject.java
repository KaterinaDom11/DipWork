package ru.iteco.fmhandroid.ui.utils;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.matcher.ViewMatchers.isRoot;

import static ru.iteco.fmhandroid.ui.utils.EspressoUtils.waitDisplayed;

import ru.iteco.fmhandroid.ui.locators.AuthLocators;
import ru.iteco.fmhandroid.ui.locators.MainLocators;
import ru.iteco.fmhandroid.ui.pages.AuthPage;

public class WeitObject {
    AuthPage authPage = new AuthPage();

    public void loginOut() {

        try {
            onView(isRoot()).perform(waitDisplayed(MainLocators.LOG_OUT_IMAGE, 5000));
            onView(MainLocators.LOG_OUT_IMAGE).perform(click());
            onView(MainLocators.LOG_OUT_BUTTON).perform(click());
        } catch (Exception e) {
        }
    }

    public void loginIn() {

        try {
            onView(isRoot()).perform(waitDisplayed(AuthLocators.LOGIN_BUTTON, 5000));
            authPage.login(DataHelper.login(), DataHelper.password());
            onView(isRoot()).perform(waitDisplayed(MainLocators.LOG_OUT_IMAGE, 5000));
        } catch (Exception e) {
        }
    }


}

