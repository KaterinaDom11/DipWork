package ru.iteco.fmhandroid.ui.locators;

import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withParent;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.Matchers.allOf;

import android.view.View;

import org.hamcrest.Matcher;

import ru.iteco.fmhandroid.R;

public class CreatorNewsLocator {

    public static final Matcher<View> HEADING_CREATOR = allOf( // Заголовок Создание
            withId(R.id.custom_app_bar_title_text_view), withText("Создание"),
            withParent(allOf(withId(R.id.container_custom_app_bar_include_on_fragment_create_edit_news),
                    isDisplayed())));

    public static final Matcher<View> NEWS_HEADING_CREATOR = allOf( //Заголовок Новости
            withId(R.id.custom_app_bar_sub_title_text_view), withText("Новости"),
            withParent(allOf(withId(R.id.container_custom_app_bar_include_on_fragment_create_edit_news),
                    isDisplayed())));

    public static final Matcher<View> CREATOR_CATEGORY =  //поле категория
            withId(R.id.news_item_category_text_auto_complete_text_view);

    public static final Matcher<View> CREATOR_TITLE = //поле Заголовок
            withId(R.id.news_item_title_text_input_edit_text);

    public static final Matcher<View> CREATOR_DATA =  //поле Дата публикации
            withId(R.id.news_item_publish_date_text_input_edit_text);

    public static final Matcher<View> CREATOR_TIME =  //поле Время
            withId(R.id.news_item_publish_time_text_input_edit_text);

    public static final Matcher<View> CREATOR_DESCRIPTION =  //поле Описание
            withId(R.id.news_item_description_text_input_edit_text);

    public static final Matcher<View> CREATOR_SAVE = //поле сохранить
            withId(R.id.save_button);

    public static final Matcher<View> CREATOR_CANCEL = //поле отмена
            withId(R.id.cancel_button);



}

