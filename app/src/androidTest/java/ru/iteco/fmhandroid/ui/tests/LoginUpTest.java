package ru.iteco.fmhandroid.ui.tests;




import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.filters.LargeTest;

import org.hamcrest.Description;
import org.hamcrest.Matcher;
import org.hamcrest.TypeSafeMatcher;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import io.qameta.allure.android.runners.AllureAndroidJUnit4;
import io.qameta.allure.kotlin.Step;
import ru.iteco.fmhandroid.R;
import ru.iteco.fmhandroid.ui.AppActivity;
import ru.iteco.fmhandroid.ui.pages.AuthPage;
import ru.iteco.fmhandroid.ui.pages.MainScreen;
import ru.iteco.fmhandroid.ui.utils.DataHelper;
import ru.iteco.fmhandroid.ui.utils.WeitObject;


@LargeTest
@RunWith(AllureAndroidJUnit4.class)
public class LoginUpTest {

    @Rule
    public ActivityScenarioRule<AppActivity> mActivityScenarioRule =
            new ActivityScenarioRule<>(AppActivity.class);

    @Before
    public void startPage() {
        weitObject.loginOut();
    }

    WeitObject weitObject = new WeitObject();
    AuthPage authPage = new AuthPage();
    MainScreen mainScreen = new MainScreen();


    @Test
    @Step("Успешаная авторизация")
    public void successfulLoginTest() {
        MainScreen mainScreen = authPage.login(DataHelper.login(), DataHelper.password());
        mainScreen.verifyOnMainPage()
                .log_out();
        authPage.verifyAuthScreen();

    }

    @Test
    @Step("Неуспешная автризация. Невалидный логин")
    public void unsuccessfulLoginTest_invalid_Login() {
        authPage.verifyAuthScreenError(DataHelper.invalidLogin(), DataHelper.password());

    }

    @Test
    @Step("Неуспешная автризация. Невалидный пароль")
    public void unsuccessfulLoginTest_invalid_Password() {
        authPage.verifyAuthScreenError(DataHelper.login(), DataHelper.invalidPassword());

    }

    @Test
    @Step("Неуспешная автризация. Пустные логин и пароль")
    public void unsuccessfulLoginTest() { //не заполненные поля логина и пароля
        authPage.verifyAuthScreenError("", "");
    }

    @Test
    @Step("Неуспешная автризация. Пустные логин.")
    public void unsuccessfulLoginTest_No_Login() {
        authPage.verifyAuthScreenError("", DataHelper.password());

    }

    @Test
    @Step("Неуспешная автризация. Пустные пароль")
    public void unsuccessfulLoginTest_No_Password() {
        authPage.verifyAuthScreenError(DataHelper.login(), "");
    }


}

