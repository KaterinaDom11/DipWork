package ru.iteco.fmhandroid.ui.tests;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.filters.LargeTest;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import io.qameta.allure.android.runners.AllureAndroidJUnit4;
import io.qameta.allure.kotlin.Step;
import ru.iteco.fmhandroid.ui.AppActivity;
import ru.iteco.fmhandroid.ui.pages.OurMissionPage;
import ru.iteco.fmhandroid.ui.utils.WeitObject;

@LargeTest
@RunWith(AllureAndroidJUnit4.class)
public class OurMissionTest {


    @Rule
    public ActivityScenarioRule<AppActivity> mActivityScenarioRule = new ActivityScenarioRule<>(AppActivity.class);

    @Before
    public void setUp() {
        weitObject.loginIn();
    }

    WeitObject weitObject = new WeitObject();

    @Test
    @Step("Проверка заголовка на странице 'Наша миссия'")
    public void HeadOurMission() {
        new OurMissionPage().verifyHeadingMission();
    }

    @Test
    @Step("Проверка цитаты и описания")
    public void QuoteMission() {
        new OurMissionPage().headingQuoteMission();
    }
}

