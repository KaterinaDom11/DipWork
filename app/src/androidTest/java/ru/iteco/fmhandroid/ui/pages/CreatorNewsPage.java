package ru.iteco.fmhandroid.ui.pages;

import static androidx.test.espresso.Espresso.onData;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.action.ViewActions.scrollTo;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.RootMatchers.isPlatformPopup;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import static org.hamcrest.Matchers.allOf;

import org.hamcrest.Matchers;

import ru.iteco.fmhandroid.ui.locators.CreatorNewsLocator;

public class CreatorNewsPage {

    MainScreen mainScreen = new MainScreen();
    NewsPage newsPage = new NewsPage();
    ControlPanelPage controlPanelPage = new ControlPanelPage();


    public CreatorNewsPage verifyHeadingCreator() { // проверка заголовка Создание при создании новости
        onView(CreatorNewsLocator.HEADING_CREATOR).check(matches(isDisplayed()));
        return this;
    }

    public CreatorNewsPage verifyHeadingCreatorNews() { // проверка заголовка Новости при создании новости
        onView(CreatorNewsLocator.NEWS_HEADING_CREATOR).check(matches(isDisplayed()));
        return this;
    }

    public CreatorNewsPage selectCategory() { // выбираем категорию
        onView(CreatorNewsLocator.CREATOR_CATEGORY).perform(click());

        return this;
    }

    public CreatorNewsPage selectCategoryByPosition(String categoryName) {
        onData(Matchers.equalTo(categoryName)).inRoot(isPlatformPopup()).perform(click());

        return this;
    }

    public CreatorNewsPage titleCreatorNews(String categoryName) {
        String categoryText = categoryName;
        onView(CreatorNewsLocator.CREATOR_TITLE).check(matches(isDisplayed()));
        onView(CreatorNewsLocator.CREATOR_TITLE).check(matches(withText(categoryText)));

        return this;
    }

    public CreatorNewsPage selectDateToday() {
        onView(CreatorNewsLocator.CREATOR_DATA).check(matches(isDisplayed())).perform(click());
        onView(withId(android.R.id.button1)).perform(click());

        return this;
    }

    public CreatorNewsPage selectTimeNaw() {
        onView(CreatorNewsLocator.CREATOR_TIME).check(matches(isDisplayed())).perform(click());
        onView(withId(android.R.id.button1)).perform(click());

        return this;
    }

    public CreatorNewsPage selectDescription(String text) { //заполняем описание
        onView(CreatorNewsLocator.CREATOR_DESCRIPTION).perform(replaceText(text), closeSoftKeyboard());
        return this;

    }

    public CreatorNewsPage pressSave() { // кликаем сохранить
        onView(CreatorNewsLocator.CREATOR_SAVE).perform(scrollTo(), click());
        return this;
    }

    public CreatorNewsPage pressCancel() { // кликаем отмена, потом подтверждаем
        onView(CreatorNewsLocator.CREATOR_CANCEL).perform(scrollTo(), click());

        onView(allOf(withId(android.R.id.button1), withText("OK"))).perform(scrollTo(), click());

        return this;
    }


    public CreatorNewsPage transitionNewsCreation() {
        mainScreen.all_News_Head_News(); //зашли на страницу Новости
        newsPage.pressButtonControl(); //нажали на панель управления
        controlPanelPage.pressButtonAdd(); // нажали на создать новость
        verifyHeadingCreator() //проверили заголовок и Новости
                .verifyHeadingCreatorNews();

        return this;
    }

    //Создание валидной новости сегодня и сейчас
    public ControlPanelPage creatorNewsTodayNaw(String category, String title, String description) {
        selectCategory().selectCategoryByPosition(category).titleCreatorNews(title).selectDateToday().selectTimeNaw().selectDescription(description).pressSave();

        return new ControlPanelPage().addNewNews();
    }


}

