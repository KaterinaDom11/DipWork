package ru.iteco.fmhandroid.ui.locators;

import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withContentDescription;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static org.hamcrest.Matchers.allOf;

import android.view.View;

import org.hamcrest.Matcher;

import ru.iteco.fmhandroid.R;

public class ControlPanelLocator {
    public static final Matcher<View> NEWS_CREATE = allOf //кнопка на форму создания новостей
            (withId(R.id.add_news_image_view),
                    withContentDescription("Кнопка добавления новости"),
                    isDisplayed());

    public static final Matcher<View> NEWS_CARD = //кнопка на форму создания новостей
            (withId(R.id.news_item_material_card_view));

}
