package ru.iteco.fmhandroid.ui.pages;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import androidx.test.core.app.ApplicationProvider;

import ru.iteco.fmhandroid.R;
import ru.iteco.fmhandroid.ui.locators.ControlPanelLocator;

public class ControlPanelPage {
    public CreatorNewsPage pressButtonAdd() {
        onView(ControlPanelLocator.NEWS_CREATE)
                .perform(click());
        return new CreatorNewsPage();
    }


    public ControlPanelPage addNewNews() { //проверка появления новой новости
        String expectedText = ApplicationProvider.getApplicationContext()
                .getString(R.string.news_control_panel);

        onView(withText(expectedText))
                .check(matches(isDisplayed()));
        return this;
    }


}
