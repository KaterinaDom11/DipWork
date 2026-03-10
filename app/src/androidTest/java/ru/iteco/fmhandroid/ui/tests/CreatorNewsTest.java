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
import ru.iteco.fmhandroid.ui.pages.ControlPanelPage;
import ru.iteco.fmhandroid.ui.pages.CreatorNewsPage;
import ru.iteco.fmhandroid.ui.utils.DataHelper;
import ru.iteco.fmhandroid.ui.utils.WeitObject;

@LargeTest
@RunWith(AllureAndroidJUnit4.class)
public class CreatorNewsTest {

    @Rule
    public ActivityScenarioRule<AppActivity> mActivityScenarioRule =
            new ActivityScenarioRule<>(AppActivity.class);

    String ads = "Объявление";
    String salary = "Зарплата";
    String birthday = "День рождения";
    String trade_union = "Профсоюз";
    String holiday = "Праздник";
    CreatorNewsPage creatorNewsPage = new CreatorNewsPage();
    ControlPanelPage controlPanelPage = new ControlPanelPage();


    @Before
    public void setUp() {
        weitObject.loginIn();
    }

    WeitObject weitObject = new WeitObject();

    @Test
    @Step("Успешное создание новости")
    public void creatValidateNews() {
        creatorNewsPage
                .transitionNewsCreation()
                .creatorNewsTodayNaw(salary, salary, DataHelper.addDescription());

    }

    @Test
    @Step("Неуспешное создание новости. Пустые поля")
    public void creatNewsEmty() {
        creatorNewsPage
                .transitionNewsCreation()
                .pressSave()
                .verifyHeadingCreator();

    }

    @Test
    @Step("Неуспешное создание новости. Заполнение только категории")
    public void creatNewsOnlyCategory() {
        creatorNewsPage
                .transitionNewsCreation()
                .selectCategory()
                .selectCategoryByPosition(ads)
                .pressSave()
                .verifyHeadingCreator();

    }

    @Test
    @Step("Неуспешное создание новости. Без заполнения даты ")
    public void creatNewsNonDate() {
        creatorNewsPage
                .transitionNewsCreation()
                .selectCategory()
                .selectCategoryByPosition(trade_union)
                .titleCreatorNews(trade_union)
                .selectTimeNaw()
                .selectDescription(DataHelper.addDescription())
                .pressSave()
                .verifyHeadingCreator();

    }

    @Test
    @Step("Неуспешное создание новости. Без заполнения времени")
    public void creatNewsNonTime() {
        creatorNewsPage
                .transitionNewsCreation()
                .selectCategory()
                .selectCategoryByPosition(birthday)
                .titleCreatorNews(birthday)
                .selectDateToday()
                .selectDescription(DataHelper.addDescription())
                .pressSave()
                .verifyHeadingCreator();

    }

    @Test
    @Step("Сброс заполненой вкладки новостей")
    public void cancelCreatNews() {
        creatorNewsPage
                .transitionNewsCreation()
                .selectCategory()
                .selectCategoryByPosition(holiday)
                .titleCreatorNews(holiday)
                .selectDateToday()
                .selectTimeNaw()
                .selectDescription(DataHelper.addDescription())
                .pressCancel();
        controlPanelPage.addNewNews();

    }

}

